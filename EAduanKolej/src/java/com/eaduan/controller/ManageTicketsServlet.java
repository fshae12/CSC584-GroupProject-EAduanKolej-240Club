package com.eaduan.controller;

import com.eaduan.dao.CategoryDAO;
import com.eaduan.dao.RoomDAO;
import com.eaduan.dao.StudentDAO;
import com.eaduan.dao.TicketDAO;
import com.eaduan.model.RoomBean;
import com.eaduan.model.StudentBean;
import com.eaduan.model.TicketBean;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/ManageTicketsServlet")
public class ManageTicketsServlet extends HttpServlet {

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
        // Only admins may view all tickets (DAO.md section 10)
        HttpSession session = request.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        // Message left by DeleteTicketServlet (shown once, then removed)
        moveFlashMessages(session, request);

        List<TicketBean> tickets = ticketDAO.getAllTickets();
        // Newest first
        Collections.sort(tickets, (a, b) -> compareByDate(b, a));

        Map<Integer, StudentBean> students = loadStudents(tickets);
        Map<Integer, RoomBean> rooms = loadRooms();

        request.setAttribute("tickets", tickets);
        request.setAttribute("categories", categoryDAO.getAllCategories());
        request.setAttribute("students", students);
        request.setAttribute("rooms", rooms);
        request.setAttribute("duplicates", findDuplicates(tickets, students));

        request.getRequestDispatcher("/manageTickets.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

  
    static Map<Integer, Boolean> findDuplicates(List<TicketBean> tickets, Map<Integer, StudentBean> students) {
        Map<Integer, Boolean> duplicates = new HashMap<>();

        List<TicketBean> oldestFirst = new ArrayList<>(tickets);
        Collections.sort(oldestFirst, (a, b) -> compareByDate(a, b));

        Set<String> seen = new HashSet<>();
        for (TicketBean t : oldestFirst) {
            if (t.getStatusId() == STATUS_RESOLVED) {
                continue;
            }
            StudentBean student = students.get(t.getStudentId());
            if (student == null) {
                continue;
            }
            String key = student.getRoomId() + "-" + t.getCategoryId();
            if (!seen.add(key)) {
                duplicates.put(t.getTicketId(), Boolean.TRUE);
            }
        }
        return duplicates;
    }

    private static int compareByDate(TicketBean a, TicketBean b) {
        int result = a.getDateCreate().compareTo(b.getDateCreate());
        return result != 0 ? result : Integer.compare(a.getTicketId(), b.getTicketId());
    }

    private Map<Integer, StudentBean> loadStudents(List<TicketBean> tickets) {
        Map<Integer, StudentBean> students = new HashMap<>();
        for (TicketBean t : tickets) {
            if (!students.containsKey(t.getStudentId())) {
                StudentBean student = studentDAO.getStudentById(t.getStudentId());
                if (student != null) {
                    students.put(t.getStudentId(), student);
                }
            }
        }
        return students;
    }

    private Map<Integer, RoomBean> loadRooms() {
        Map<Integer, RoomBean> rooms = new HashMap<>();
        for (RoomBean room : roomDAO.getAllRooms()) {
            rooms.put(room.getRoomId(), room);
        }
        return rooms;
    }

    private void moveFlashMessages(HttpSession session, HttpServletRequest request) {
        for (String name : new String[]{"successMessage", "errorMessage"}) {
            Object message = session.getAttribute(name);
            if (message != null) {
                request.setAttribute(name, message);
                session.removeAttribute(name);
            }
        }
    }
}