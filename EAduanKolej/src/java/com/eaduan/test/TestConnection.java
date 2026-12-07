/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eaduan.test;

import com.eaduan.util.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author PC
 */
public class TestConnection {
    public static void main(String[] args) {

        try {
            Connection conn = DBConnection.createConnection();

            System.out.println("Database connection successful!");

            conn.close();

        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            System.out.println(e.getMessage());
        }
    }
}
