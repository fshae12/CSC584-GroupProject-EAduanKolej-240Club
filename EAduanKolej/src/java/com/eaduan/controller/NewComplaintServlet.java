package com.eaduan.controller;

import com.eaduan.dao.CategoryDAO;
import com.eaduan.dao.RoomDAO;
import com.eaduan.dao.TicketDAO;
import com.eaduan.model.CategoryBean;
import com.eaduan.model.RoomBean;
import com.eaduan.model.StudentBean;
import com.eaduan.model.TicketBean;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/NewComplaintServlet")
public class NewComplaintServlet extends HttpServlet {

    private TicketDAO ticketDAO;
    private CategoryDAO categoryDAO;
    private RoomDAO roomDAO;

    @Override
    public void init() {
        ticketDAO = new TicketDAO();
        categoryDAO = new CategoryDAO();
        roomDAO = new RoomDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        StudentBean student = getAuthenticatedStudent(request, response);
        if (student == null) {
            return;
        }
        showForm(request, response, student);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        StudentBean student = getAuthenticatedStudent(request, response);
        if (student == null) {
            return;
        }

        String title = trim(request.getParameter("title"));
        String description = trim(request.getParameter("description"));
        String categoryIdStr = trim(request.getParameter("categoryId"));

        if (title.isEmpty() || description.isEmpty() || categoryIdStr.isEmpty()) {
            fail(request, response, student, "Please fill in the title, category, and description.");
            return;
        }
        if (title.length() > 100) {
            fail(request, response, student, "Title must not exceed 100 characters.");
            return;
        }
        if (description.length() > 1000) {
            fail(request, response, student, "Description must not exceed 1000 characters.");
            return;
        }

        int categoryId;
        try {
            categoryId = Integer.parseInt(categoryIdStr);
        } catch (NumberFormatException e) {
            fail(request, response, student, "Please select a valid category.");
            return;
        }

        List<CategoryBean> categories = categoryDAO.getAllCategories();
        if (!categoryExists(categories, categoryId)) {
            fail(request, response, student, "Please select a valid category.");
            return;
        }

        TicketBean ticket = new TicketBean();
        ticket.setTitle(title);
        ticket.setDescription(description);
        ticket.setStudentId(student.getStudentId());
        ticket.setCategoryId(categoryId);

        String status = ticketDAO.createTicket(ticket);

        if ("SUCCESS".equals(status)) {
            HttpSession session = request.getSession(false);
            session.setAttribute("successMessage", "Your complaint has been submitted.");
            response.sendRedirect(request.getContextPath() + "/MyTicketsServlet");
        } else if ("DATABASE_ERROR".equals(status)) {
            fail(request, response, student, "Database error. Please try again.");
        } else {
            fail(request, response, student, "Could not submit your complaint. Please try again.");
        }
    }

    private StudentBean getAuthenticatedStudent(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"student".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return null;
        }
        Object user = session.getAttribute("loggedInUser");
        if (!(user instanceof StudentBean)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return null;
        }
        return (StudentBean) user;
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response, StudentBean student)
            throws ServletException, IOException {
        List<CategoryBean> categories = categoryDAO.getAllCategories();
        RoomBean room = findRoom(student.getRoomId());

        request.setAttribute("student", student);
        request.setAttribute("room", room);
        request.setAttribute("categories", categories);
        if (categories.isEmpty() && request.getAttribute("errorMessage") == null) {
            request.setAttribute("errorMessage", "Could not load complaint categories.");
        }
        request.getRequestDispatcher("/newComplaint.jsp").forward(request, response);
    }

    private void fail(HttpServletRequest request, HttpServletResponse response,
            StudentBean student, String message) throws ServletException, IOException {
        request.setAttribute("errorMessage", message);
        showForm(request, response, student);
    }

    private RoomBean findRoom(int roomId) {
        for (RoomBean room : roomDAO.getAllRooms()) {
            if (room.getRoomId() == roomId) {
                return room;
            }
        }
        return null;
    }

    private boolean categoryExists(List<CategoryBean> categories, int categoryId) {
        for (CategoryBean c : categories) {
            if (c.getCategoryId() == categoryId) {
                return true;
            }
        }
        return false;
    }

    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
