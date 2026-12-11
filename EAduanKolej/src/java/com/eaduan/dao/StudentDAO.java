/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.

package com.eaduan.dao;

import com.eaduan.model.StudentBean;
import com.eaduan.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class StudentDAO {

    public String registerStudent(StudentBean studentBean) {

        String sql = "INSERT INTO STUDENT "
                + "(studentName, matrikNo, studentPhoneNo, "
                + "studentEmail, studentPassword, roomId) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, studentBean.getStudentName());
            ps.setString(2, studentBean.getMatrikNo());
            ps.setString(3, studentBean.getStudentPhoneNo());
            ps.setString(4, studentBean.getStudentEmail());
            ps.setString(5, studentBean.getStudentPassword());
            ps.setInt(6, studentBean.getRoomId());
            int result = ps.executeUpdate();

            if (result > 0) {
                return "SUCCESS";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "DATABASE_ERROR";
        }
        return "Registration failed";
    }

    public String authenticateStudent(StudentBean studentBean) {

        String email = studentBean.getStudentEmail();
        String password = studentBean.getStudentPassword();
        String sql = "SELECT * FROM STUDENT WHERE studentEmail = ? AND studentPassword = ?";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    studentBean.setStudentId(rs.getInt("studentId"));
                    studentBean.setStudentName(rs.getString("studentName"));
                    return "SUCCESS";
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "DATABASE_ERROR";
        }
        return "Invalid email or password";
    }

    public StudentBean getStudentById(int studentId) {
        String sql = "SELECT * FROM STUDENT WHERE studentId = ?";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    StudentBean student = new StudentBean();
                    student.setStudentId(rs.getInt("studentId"));
                    student.setStudentName(rs.getString("studentName"));
                    student.setMatrikNo(rs.getString("matrikNo"));
                    student.setStudentPhoneNo(rs.getString("studentPhoneNo"));
                    student.setStudentEmail(rs.getString("studentEmail"));
                    student.setRoomId(rs.getInt("roomId"));

                    return student;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String updateStudent(StudentBean studentBean) {

        String sql = "UPDATE STUDENT SET studentName = ?, "
                + "studentPhoneNo = ?, studentEmail = ?, "
                + "roomId = ? WHERE studentId = ?";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentBean.getStudentName());
            ps.setString(2, studentBean.getStudentPhoneNo());
            ps.setString(3, studentBean.getStudentEmail());
            ps.setInt(4, studentBean.getRoomId());
            ps.setInt(5, studentBean.getStudentId());

            int result = ps.executeUpdate();
            if (result > 0) {
                return "SUCCESS";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "DATABASE_ERROR";
        }
        return "Update failed";
    }
}
 */
package com.eaduan.dao;

import com.eaduan.model.StudentBean;
import com.eaduan.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    public String registerStudent(StudentBean studentBean) {

        String sql = "INSERT INTO STUDENT "
                + "(studentName, matrikNo, studentPhoneNo, "
                + "studentEmail, studentPassword, roomId) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, studentBean.getStudentName());
            ps.setString(2, studentBean.getMatrikNo());
            ps.setString(3, studentBean.getStudentPhoneNo());
            ps.setString(4, studentBean.getStudentEmail());
            ps.setString(5, studentBean.getStudentPassword());
            ps.setInt(6, studentBean.getRoomId());
            int result = ps.executeUpdate();

            if (result > 0) {
                return "SUCCESS";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "DATABASE_ERROR";
        }
        return "Registration failed";
    }

    public boolean emailExists(String email) {
        return exists("SELECT 1 FROM STUDENT WHERE LOWER(studentEmail) = LOWER(?)", email);
    }

    public boolean matrikNoExists(String matrikNo) {
        return exists("SELECT 1 FROM STUDENT WHERE matrikNo = ?", matrikNo);
    }

    private boolean exists(String sql, String value) {
        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, value);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public String authenticateStudent(StudentBean studentBean) {

        String email = studentBean.getStudentEmail();
        String password = studentBean.getStudentPassword();
        String sql = "SELECT * FROM STUDENT WHERE studentEmail = ? AND studentPassword = ?";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    studentBean.setStudentId(rs.getInt("studentId"));
                    studentBean.setStudentName(rs.getString("studentName"));
                    return "SUCCESS";
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "DATABASE_ERROR";
        }
        return "Invalid email or password";
    }

    public StudentBean getStudentById(int studentId) {
        String sql = "SELECT * FROM STUDENT WHERE studentId = ?";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    StudentBean student = new StudentBean();
                    student.setStudentId(rs.getInt("studentId"));
                    student.setStudentName(rs.getString("studentName"));
                    student.setMatrikNo(rs.getString("matrikNo"));
                    student.setStudentPhoneNo(rs.getString("studentPhoneNo"));
                    student.setStudentEmail(rs.getString("studentEmail"));
                    student.setRoomId(rs.getInt("roomId"));

                    return student;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public String updateStudent(StudentBean studentBean) {

        String sql = "UPDATE STUDENT SET studentName = ?, "
                + "studentPhoneNo = ?, studentEmail = ?, "
                + "roomId = ? WHERE studentId = ?";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentBean.getStudentName());
            ps.setString(2, studentBean.getStudentPhoneNo());
            ps.setString(3, studentBean.getStudentEmail());
            ps.setInt(4, studentBean.getRoomId());
            ps.setInt(5, studentBean.getStudentId());

            int result = ps.executeUpdate();
            if (result > 0) {
                return "SUCCESS";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "DATABASE_ERROR";
        }
        return "Update failed";
    }
}
