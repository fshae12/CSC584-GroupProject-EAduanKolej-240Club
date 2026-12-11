package com.eaduan.controller;

import com.eaduan.dao.RoomDAO;
import com.eaduan.dao.StudentDAO;
import com.eaduan.model.RoomBean;
import com.eaduan.model.StudentBean;
import java.io.IOException;
import java.util.List;
import java.util.regex.Pattern;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    // Same rules as the pattern attributes in register.jsp
    private static final Pattern MATRIK_PATTERN = Pattern.compile("[0-9]{10}");
    private static final Pattern PHONE_PATTERN = Pattern.compile("01[0-9]-?[0-9]{7,8}");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("[^@\\s]+@[^@\\s]+\\.[^@\\s]+");

    private static final int MIN_PASSWORD_LENGTH = 8;

    private StudentDAO studentDAO;
    private RoomDAO roomDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
        roomDAO = new RoomDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        showForm(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Must be set before the first getParameter() so names with accents/Malay characters are read correctly
        request.setCharacterEncoding("UTF-8");

        String studentName = trim(request.getParameter("studentName"));
        String matrikNo = trim(request.getParameter("matrikNo"));
        String phoneNo = trim(request.getParameter("studentPhoneNo"));
        String email = trim(request.getParameter("studentEmail"));
        String roomIdStr = trim(request.getParameter("roomId"));
        String password = request.getParameter("studentPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        // 1. Required fields
        if (studentName.isEmpty() || matrikNo.isEmpty() || phoneNo.isEmpty() || email.isEmpty()
                || roomIdStr.isEmpty() || password == null || password.isEmpty()) {
            fail(request, response, "Please fill in all required fields.");
            return;
        }

        // 2. Field formats and lengths (columns: name 100, email 100, phone 15)
        if (studentName.length() > 100) {
            fail(request, response, "Full name must not be longer than 100 characters.");
            return;
        }
        if (!MATRIK_PATTERN.matcher(matrikNo).matches()) {
            fail(request, response, "Matric no. must be exactly 10 digits.");
            return;
        }
        if (!PHONE_PATTERN.matcher(phoneNo).matches()) {
            fail(request, response, "Phone no. must be in the format 01X-XXXXXXX.");
            return;
        }
        if (email.length() > 100 || !EMAIL_PATTERN.matcher(email).matches()) {
            fail(request, response, "Please enter a valid email address.");
            return;
        }

        // 3. Password
        if (password.length() < MIN_PASSWORD_LENGTH) {
            fail(request, response, "Password must be at least " + MIN_PASSWORD_LENGTH + " characters.");
            return;
        }
        if (!password.equals(confirmPassword)) {
            fail(request, response, "Passwords do not match.");
            return;
        }

        // 4. Room must be a real room (avoids a foreign key error from the database)
        int roomId;
        try {
            roomId = Integer.parseInt(roomIdStr);
        } catch (NumberFormatException e) {
            fail(request, response, "Please select a valid room.");
            return;
        }
        if (!roomExists(roomId)) {
            fail(request, response, "Please select a valid room.");
            return;
        }

        // 5. Email and matric no. must not be registered already
        if (studentDAO.emailExists(email)) {
            fail(request, response, "This email is already registered.");
            return;
        }
        if (studentDAO.matrikNoExists(matrikNo)) {
            fail(request, response, "This matric no. is already registered.");
            return;
        }

        // 6. Save. Phone is stored without the dash, same as the sample data (0123456781)
        StudentBean student = new StudentBean();
        student.setStudentName(studentName);
        student.setMatrikNo(matrikNo);
        student.setStudentPhoneNo(phoneNo.replace("-", ""));
        student.setStudentEmail(email);
        student.setStudentPassword(password);
        student.setRoomId(roomId);

        String status = studentDAO.registerStudent(student);

        if ("SUCCESS".equals(status)) {
            request.setAttribute("successMessage", "Registration successful. You can now log in.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } else if ("DATABASE_ERROR".equals(status)) {
            fail(request, response, "Database error. Please try again.");
        } else {
            fail(request, response, "Registration failed. Please try again.");
        }
    }

    /** Loads the rooms for the dropdown and shows register.jsp. */
    private void showForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<RoomBean> rooms = roomDAO.getAllRooms();
        request.setAttribute("rooms", rooms);
        if (rooms.isEmpty() && request.getAttribute("errorMessage") == null) {
            request.setAttribute("errorMessage", "Could not load the room list. Please try again later.");
        }
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }

    /** Shows register.jsp again with an error message. register.jsp refills the fields from the request parameters. */
    private void fail(HttpServletRequest request, HttpServletResponse response, String message)
            throws ServletException, IOException {
        request.setAttribute("errorMessage", message);
        showForm(request, response);
    }

    private boolean roomExists(int roomId) {
        for (RoomBean room : roomDAO.getAllRooms()) {
            if (room.getRoomId() == roomId) {
                return true;
            }
        }
        return false;
    }

    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }
}