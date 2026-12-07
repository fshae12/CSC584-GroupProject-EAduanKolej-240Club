/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eaduan.dao;

import com.eaduan.model.AdminBean;
import com.eaduan.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author PC
 */
public class AdminDAO {
    public String authenticateAdmin(AdminBean adminBean) {
        String email = adminBean.getAdminEmail();
        String password = adminBean.getAdminPassword();
        String sql = "SELECT * FROM ADMIN WHERE adminEmail = ? AND adminPassword = ?";

        try (Connection conn = DBConnection.createConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    adminBean.setAdminId(rs.getInt("adminId"));
                    adminBean.setAdminName(rs.getString("adminName"));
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
