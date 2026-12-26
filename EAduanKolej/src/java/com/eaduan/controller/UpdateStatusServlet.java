package com.eaduan.controller;

import com.eaduan.dao.CategoryDAO;
import com.eaduan.dao.RoomDAO;
import com.eaduan.dao.StudentDAO;
import com.eaduan.dao.TicketDAO;
import com.eaduan.model.CategoryBean;
import com.eaduan.model.RoomBean;
import com.eaduan.model.StudentBean;
import com.eaduan.model.TechnicianBean;
import com.eaduan.model.TicketBean;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/UpdateStatusServlet")
public class UpdateStatusServlet extends HttpServlet {

    private static final int STATUS_IN_PROGRESS = 2;
    private static final int STATUS_RESOLVED = 3;

    private TicketDAO ticketDAO;
    private CategoryDAO categoryDAO;
    private StudentDAO studentDAO;
    private RoomDAO roomDAO;

    @Override
    public void init() {
        ticketDAO = new TicketDAO();
        categoryDAO = new CategoryDAO();
        studentDAO = new StudentDAO();
        roomDAO = new RoomDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        TechnicianBean tech = getAuthenticatedTechnician(request, response);
        if (tech == null) {
            return;
        }

        HttpSession session = request.getSession(false);
        int ticketId;
        try {
            ticketId = Integer.parseInt(trim(request.getParameter("ticketId")));
        } catch (NumberFormatException e) {
            session.setAttribute("errorMessage", "Invalid ticket ID.");
            response.sendRedirect(request.getContextPath() + "/TechnicianDashboardServlet");
            return;
        }

        TicketBean ticket = ticketDAO.getTicketById(ticketId);
        if (ticket == null) {
            session.setAttribute("errorMessage", "Ticket #" + ticketId + " was not found.");
            response.sendRedirect(request.getContextPath() + "/TechnicianDashboardServlet");
            return;
        }

        Map<Integer, CategoryBean> categoryMap = loadCategoryMap();
        CategoryBean category = categoryMap.get(ticket.getCategoryId());
        if (category == null || category.getDepartmentId() != tech.getDepartmentId()) {
            session.setAttribute("errorMessage", "You can only update tickets in your own department.");
            response.sendRedirect(request.getContextPath() + "/TechnicianDashboardServlet");
            return;
        }

        StudentBean student = studentDAO.getStudentById(ticket.getStudentId());
        RoomBean room = (student != null) ? findRoom(student.getRoomId()) : null;

        request.setAttribute("ticket", ticket);
        request.setAttribute("category", category);
        request.setAttribute("student", student);
        request.setAttribute("room", room);
        request.getRequestDispatcher("/updateStatus.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        TechnicianBean tech = getAuthenticatedTechnician(request, response);
        if (tech == null) {
            return;
        }

        HttpSession session = request.getSession(false);
        int ticketId;
        int statusId;
        try {
            ticketId = Integer.parseInt(trim(request.getParameter("ticketId")));
            statusId = Integer.parseInt(trim(request.getParameter("statusId")));
        } catch (NumberFormatException e) {
            session.setAttribute("errorMessage", "Invalid ticket or status selection.");
            response.sendRedirect(request.getContextPath() + "/TechnicianDashboardServlet");
            return;
        }

        if (statusId != STATUS_IN_PROGRESS && statusId != STATUS_RESOLVED) {
            session.setAttribute("errorMessage", "Technicians can only set status to In Progress or Resolved.");
            response.sendRedirect(request.getContextPath() + "/TechnicianDashboardServlet");
            return;
        }

        TicketBean ticket = ticketDAO.getTicketById(ticketId);
        if (ticket == null) {
            session.setAttribute("errorMessage", "Ticket #" + ticketId + " was not found.");
            response.sendRedirect(request.getContextPath() + "/TechnicianDashboardServlet");
            return;
        }

        Map<Integer, CategoryBean> categoryMap = loadCategoryMap();
        CategoryBean category = categoryMap.get(ticket.getCategoryId());
        if (category == null || category.getDepartmentId() != tech.getDepartmentId()) {
            session.setAttribute("errorMessage", "You can only update tickets in your own department.");
            response.sendRedirect(request.getContextPath() + "/TechnicianDashboardServlet");
            return;
        }

        String result = ticketDAO.updateTicketStatus(ticketId, tech.getTechnicianId(), statusId);

        if ("SUCCESS".equals(result)) {
            session.setAttribute("successMessage", "Ticket #" + ticketId + " status updated.");
        } else if ("Invalid status".equals(result)) {
            session.setAttribute("errorMessage", "Invalid status value.");
        } else if ("DATABASE_ERROR".equals(result)) {
            session.setAttribute("errorMessage", "Database error. Please try again.");
        } else {
            session.setAttribute("errorMessage", "Could not update ticket #" + ticketId + ".");
        }

        response.sendRedirect(request.getContextPath() + "/TechnicianDashboardServlet");
    }

    private TechnicianBean getAuthenticatedTechnician(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null || !"technician".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return null;
        }
        Object user = session.getAttribute("loggedInUser");
        if (!(user instanceof TechnicianBean)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return null;
        }
        return (TechnicianBean) user;
    }

    private Map<Integer, CategoryBean> loadCategoryMap() {
        Map<Integer, CategoryBean> map = new HashMap<>();
        for (CategoryBean cat : categoryDAO.getAllCategories()) {
            map.put(cat.getCategoryId(), cat);
        }
        return map;
    }

    private RoomBean findRoom(int roomId) {
        for (RoomBean room : roomDAO.getAllRooms()) {
            if (room.getRoomId() == roomId) {
                return room;
            }
        }
        return null;
    }

    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
