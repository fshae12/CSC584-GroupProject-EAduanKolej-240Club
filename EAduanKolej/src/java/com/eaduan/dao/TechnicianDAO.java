/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eaduan.dao;

import com.eaduan.model.TechnicianBean;
import com.eaduan.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author PC
 */
public class TechnicianDAO {

    public String authenticateTechnician(TechnicianBean technicianBean) {
        String email = technicianBean.getTechnicianEmail();
        String password = technicianBean.getTechnicianPassword();
        String sql = "SELECT * FROM TECHNICIAN WHERE technicianEmail = ? AND technicianPassword = ?";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    technicianBean.setTechnicianId(rs.getInt("technicianId"));
                    technicianBean.setTechnicianName(rs.getString("technicianName"));
                    technicianBean.setDepartmentId(rs.getInt("departmentId"));

                    return "SUCCESS";
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "DATABASE_ERROR";
        }
        return "Invalid email or password";
    }
}
