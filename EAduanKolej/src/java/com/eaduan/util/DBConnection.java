/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eaduan.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author PC
 */
public class DBConnection {
    public static Connection createConnection() 
        throws SQLException {

        String url = "jdbc:derby://localhost:1527/EAduanKolej";
        String username = "adminKolej";
        String password = "PasswordDB";
        Connection conn = DriverManager.getConnection(url, username, password);

        return conn;
    }
}
