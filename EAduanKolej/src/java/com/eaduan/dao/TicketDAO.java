/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eaduan.dao;

import com.eaduan.model.TicketBean;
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
public class TicketDAO {

    public String createTicket(TicketBean ticketBean) {
        String sql = "INSERT INTO TICKET "
                + "(title, description, studentId, categoryId, statusId) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ticketBean.getTitle());
            ps.setString(2, ticketBean.getDescription());
            ps.setInt(3, ticketBean.getStudentId());
            ps.setInt(4, ticketBean.getCategoryId());
            ps.setInt(5, 1);
            int result = ps.executeUpdate();

            if (result > 0) {
                return "SUCCESS";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "DATABASE_ERROR";
        }
        return "Failed to create ticket";
    }

    public List<TicketBean> getTicketsByStudentId(int studentId) {
        List<TicketBean> tickets = new ArrayList<>();
        String sql = "SELECT * FROM TICKET WHERE studentId = ?";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    tickets.add(mapTicket(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tickets;
    }

    //getAllTicket() method
    public List<TicketBean> getAllTickets() {

        List<TicketBean> tickets = new ArrayList<>();
        String sql = "SELECT * FROM TICKET";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                tickets.add(mapTicket(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tickets;
    }

    //getTicektsByDepartmentId() method
    public List<TicketBean> getTicketsByDepartmentId(int departmentId) {
        List<TicketBean> tickets = new ArrayList<>();
        String sql = "SELECT T.* FROM TICKET T "
                + "JOIN CATEGORY C ON T.categoryId = C.categoryId "
                + "WHERE C.departmentId = ?";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, departmentId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    tickets.add(mapTicket(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tickets;
    }

    //getTicketById() method
    public TicketBean getTicketById(int ticketId) {
        String sql = "SELECT * FROM TICKET WHERE ticketId = ?";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ticketId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapTicket(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    //mapTicket method
    private TicketBean mapTicket(ResultSet rs) throws SQLException {
        TicketBean ticket = new TicketBean();

        ticket.setTicketId(rs.getInt("ticketId"));
        ticket.setTitle(rs.getString("title"));
        ticket.setDescription(rs.getString("description"));
        ticket.setDateCreate(rs.getTimestamp("dateCreate"));
        ticket.setDateSolve(rs.getTimestamp("dateSolve"));
        ticket.setStudentId(rs.getInt("studentId"));
        ticket.setCategoryId(rs.getInt("categoryId"));
        int technicianId = rs.getInt("technicianId");

        if (rs.wasNull()) {
            ticket.setTechnicianId(null);
        } else {
            ticket.setTechnicianId(technicianId);
        }

        ticket.setStatusId(rs.getInt("statusId"));
        return ticket;
    }

    //updateTicketStatus() method
    public String updateTicketStatus(int ticketId, int technicianId, int statusId) {
        if (statusId != 2 && statusId != 3) {
            return "Invalid status";
        }

        String sql = "UPDATE TICKET SET technicianId = ?, "
                + "statusId = ?, dateSolve = "
                + "CASE WHEN ? = 3 THEN CURRENT_TIMESTAMP ELSE NULL END "
                + "WHERE ticketId = ?";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, technicianId);
            ps.setInt(2, statusId);
            ps.setInt(3, statusId);
            ps.setInt(4, ticketId);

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

    //deleteTicket()
    public String deleteTicket(int ticketId) {
        String sql = "DELETE FROM TICKET WHERE ticketId = ?";

        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ticketId);

            int result = ps.executeUpdate();
            if (result > 0) {
                return "SUCCESS";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "DATABASE_ERROR";
        }
        return "Delete failed";
    }
}
