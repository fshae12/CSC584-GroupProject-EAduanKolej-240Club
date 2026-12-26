package com.eaduan.controller;

import com.eaduan.dao.CategoryDAO;
import com.eaduan.dao.TicketDAO;
import com.eaduan.model.StudentBean;
import com.eaduan.model.TicketBean;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/MyTicketsServlet")
public class MyTicketsServlet extends HttpServlet {

    private TicketDAO ticketDAO;
    private CategoryDAO categoryDAO;

    @Override
    public void init() {
        ticketDAO = new TicketDAO();
        categoryDAO = new CategoryDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Only students may view their own tickets
        HttpSession session = request.getSession(false);
        if (session == null
                || !"student".equals(session.getAttribute("role"))
                || !(session.getAttribute("loggedInUser") instanceof StudentBean)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }
        StudentBean student = (StudentBean) session.getAttribute("loggedInUser");

        // Message left by NewComplaintServlet (shown once, then removed)
        for (String name : new String[]{"successMessage", "errorMessage"}) {
            Object message = session.getAttribute(name);
            if (message != null) {
                request.setAttribute(name, message);
                session.removeAttribute(name);
            }
        }

        List<TicketBean> tickets = ticketDAO.getTicketsByStudentId(student.getStudentId());

        // Newest first
        Collections.sort(tickets, (a, b) -> {
            int byDate = b.getDateCreate().compareTo(a.getDateCreate());
            return byDate != 0 ? byDate : Integer.compare(b.getTicketId(), a.getTicketId());
        });

        request.setAttribute("tickets", tickets);
        request.setAttribute("categories", categoryDAO.getAllCategories());

        request.getRequestDispatcher("/myTickets.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
