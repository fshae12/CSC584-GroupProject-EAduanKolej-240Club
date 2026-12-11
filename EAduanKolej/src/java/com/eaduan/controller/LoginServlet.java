package com.eaduan.controller;

import com.eaduan.dao.AdminDAO;
import com.eaduan.dao.StudentDAO;
import com.eaduan.dao.TechnicianDAO;
import com.eaduan.model.AdminBean;
import com.eaduan.model.StudentBean;
import com.eaduan.model.TechnicianBean;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private StudentDAO studentDAO;
    private TechnicianDAO technicianDAO;
    private AdminDAO adminDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
        technicianDAO = new TechnicianDAO();
        adminDAO = new AdminDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String role = request.getParameter("role");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email != null) {
            email = email.trim();
        }
        if (role != null) {
            role = role.trim().toLowerCase();
        }

        if (email == null || email.isEmpty() || password == null || password.isEmpty()) {
            request.setAttribute("errorMessage", "Please enter both email and password.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        String status = "Invalid email or password";
        Object userObj = null;

        if ("student".equals(role)) {
            StudentBean student = new StudentBean();
            student.setStudentEmail(email);
            student.setStudentPassword(password);
            status = studentDAO.authenticateStudent(student);
            userObj = student;
        } else if ("technician".equals(role)) {
            TechnicianBean tech = new TechnicianBean();
            tech.setTechnicianEmail(email);
            tech.setTechnicianPassword(password);
            status = technicianDAO.authenticateTechnician(tech);
            userObj = tech;
        } else if ("admin".equals(role)) {
            AdminBean admin = new AdminBean();
            admin.setAdminEmail(email);
            admin.setAdminPassword(password);
            status = adminDAO.authenticateAdmin(admin);
            userObj = admin;
        } else {
            StudentBean student = new StudentBean();
            student.setStudentEmail(email);
            student.setStudentPassword(password);
            status = studentDAO.authenticateStudent(student);
            if ("SUCCESS".equals(status)) {
                role = "student";
                userObj = student;
            } else if (!"DATABASE_ERROR".equals(status)) {
                TechnicianBean tech = new TechnicianBean();
                tech.setTechnicianEmail(email);
                tech.setTechnicianPassword(password);
                status = technicianDAO.authenticateTechnician(tech);
                if ("SUCCESS".equals(status)) {
                    role = "technician";
                    userObj = tech;
                } else if (!"DATABASE_ERROR".equals(status)) {
                    AdminBean admin = new AdminBean();
                    admin.setAdminEmail(email);
                    admin.setAdminPassword(password);
                    status = adminDAO.authenticateAdmin(admin);
                    if ("SUCCESS".equals(status)) {
                        role = "admin";
                        userObj = admin;
                    }
                }
            }
        }

        if ("SUCCESS".equals(status)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("role", role);
            session.setAttribute("loggedInUser", userObj);

            if ("admin".equals(role)) {
                response.sendRedirect(request.getContextPath() + "/adminDashboard.jsp");
            } else if ("technician".equals(role)) {
                response.sendRedirect(request.getContextPath() + "/technicianDashboard.jsp");
            } else {
                response.sendRedirect(request.getContextPath() + "/studentDashboard.jsp");
            }
        } else if ("DATABASE_ERROR".equals(status)) {
            request.setAttribute("errorMessage", "Database error. Please try again.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } else {
            request.setAttribute("errorMessage", "Invalid email or password.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
        