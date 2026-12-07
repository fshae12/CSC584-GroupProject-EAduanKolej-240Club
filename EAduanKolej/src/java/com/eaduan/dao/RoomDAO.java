/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eaduan.dao;

import com.eaduan.model.RoomBean;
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
public class RoomDAO {

    public List<RoomBean> getAllRooms() {
        List<RoomBean> rooms = new ArrayList<>();
        String sql = "SELECT * FROM ROOM";
        try (Connection conn = DBConnection.createConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                RoomBean room = new RoomBean();
                room.setRoomId(rs.getInt("roomId"));
                room.setRoomName(rs.getString("roomName"));
                room.setBlock(rs.getString("block"));
                rooms.add(room);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rooms;
    }
}
