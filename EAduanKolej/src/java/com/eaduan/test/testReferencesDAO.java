/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eaduan.test;

import com.eaduan.dao.CategoryDAO;
import com.eaduan.dao.DepartmentDAO;
import com.eaduan.dao.RoomDAO;
import com.eaduan.dao.StatusDAO;
import com.eaduan.model.CategoryBean;
import com.eaduan.model.DepartmentBean;
import com.eaduan.model.RoomBean;
import com.eaduan.model.StatusBean;

public class testReferencesDAO {

    public static void main(String[] args) {

        // TEST 1: CATEGORY
        System.out.println("=== CATEGORY ===");

        CategoryDAO categoryDAO = new CategoryDAO();

        for (CategoryBean c : categoryDAO.getAllCategories()) {
            System.out.println(c.getCategoryId() + " | "
                    + c.getCategoryName() + " | "
                    + c.getPriorityLevel() + " | "
                    + c.getDepartmentId());
        }

        // TEST 2: DEPARTMENT
        System.out.println("\n=== DEPARTMENT ===");

        DepartmentDAO departmentDAO = new DepartmentDAO();

        for (DepartmentBean d : departmentDAO.getAllDepartments()) {
            System.out.println(d.getDepartmentId() + " | "
                    + d.getDepartmentName());
        }

        // TEST 3: ROOM
        System.out.println("\n=== ROOM ===");

        RoomDAO roomDAO = new RoomDAO();

        for (RoomBean r : roomDAO.getAllRooms()) {
            System.out.println(r.getRoomId() + " | "
                    + r.getRoomName() + " | "
                    + r.getBlock());
        }

        // TEST 4: STATUS
        System.out.println("\n=== STATUS ===");

        StatusDAO statusDAO = new StatusDAO();

        for (StatusBean s : statusDAO.getAllStatus()) {
            System.out.println(s.getStatusId() + " | "
                    + s.getStatusName());
        }
    }
}