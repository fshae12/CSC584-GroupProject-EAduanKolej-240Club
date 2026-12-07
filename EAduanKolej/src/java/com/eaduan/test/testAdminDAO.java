/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eaduan.test;

import com.eaduan.dao.AdminDAO;
import com.eaduan.model.AdminBean;

/**
 *
 * @author PC
 */
public class testAdminDAO {
    public static void main(String[] args) {

        AdminBean admin = new AdminBean();

        admin.setAdminEmail("admin@admin.uitm.edu.my");
        admin.setAdminPassword("adminkolejuitm");

        AdminDAO dao = new AdminDAO();

        String result = dao.authenticateAdmin(admin);

        System.out.println(result);
    }
}
