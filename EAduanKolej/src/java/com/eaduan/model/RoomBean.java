/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eaduan.model;

import java.io.Serializable;

/**
 *
 * @author PC
 */
public class RoomBean implements Serializable {
    private int roomId;
    private String roomName;
    private String block;
    
    public RoomBean() {
        
    }

    public RoomBean(int roomId, String roomName, String block) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.block = block;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }
    
}
