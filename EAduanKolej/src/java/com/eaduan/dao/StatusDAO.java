/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eaduan.dao;

import com.eaduan.model.StatusBean;
import com.eaduan.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author PC
 */
public class StatusDAO {

    public List<StatusBean> getAllStatus() {
        List<StatusBean> statuses = new ArrayList<>();
        String sql = "SELECT * FROM STATUS";
        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                StatusBean status = new StatusBean();
                status.setStatusId(rs.getInt("statusId"));
                status.setStatusName(rs.getString("statusName"));
                statuses.add(status);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return statuses;
    }
}
