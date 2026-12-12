package com.eaduan.controller;

import com.eaduan.dao.TicketDAO;
import com.eaduan.model.TicketBean;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/DeleteTicketServlet")
public class DeleteTicketServlet extends HttpServlet {

    private TicketDAO ticketDAO;

    @Override
    public void init() {
        ticketDAO = new TicketDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/ManageTicketsServlet");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String ticketIdStr = request.getParameter("ticketId");
        int ticketId;
        try {
            ticketId = Integer.parseInt(ticketIdStr == null ? "" : ticketIdStr.trim());
        } catch (NumberFormatException e) {
            session.setAttribute("errorMessage", "Invalid ticket.");
            response.sendRedirect(request.getContextPath() + "/ManageTicketsServlet");
            return;
        }

        TicketBean ticket = ticketDAO.getTicketById(ticketId);
        if (ticket == null) {
            session.setAttribute("errorMessage", "Ticket #" + ticketId + " was not found. It may already be deleted.");
            response.sendRedirect(request.getContextPath() + "/ManageTicketsServlet");
            return;
        }

        String status = ticketDAO.deleteTicket(ticketId);

        if ("SUCCESS".equals(status)) {
            session.setAttribute("successMessage", "Ticket #" + ticketId + " has been deleted.");
        } else if ("DATABASE_ERROR".equals(status)) {
            session.setAttribute("errorMessage", "Database error. Please try again.");
        } else {
            session.setAttribute("errorMessage", "Could not delete ticket #" + ticketId + ".");
        }

        response.sendRedirect(request.getContextPath() + "/ManageTicketsServlet");
    }
}