/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eaduan.test;

import com.eaduan.dao.TechnicianDAO;
import com.eaduan.model.TechnicianBean;

/**
 *
 * @author PC
 */
public class testTechnicianDAO {
    public static void main(String[] args) {
        TechnicianBean technician = new TechnicianBean();

        technician.setTechnicianEmail("ahmad@staff.uitm.edu.my");
        technician.setTechnicianPassword("tech123");
        TechnicianDAO dao = new TechnicianDAO();
        String result = dao.authenticateTechnician(technician);
        System.out.println(result);
        
        if ("SUCCESS".equals(result)) {
            System.out.println("Technician ID: " + technician.getTechnicianId());
            System.out.println("Name: " + technician.getTechnicianName());
            System.out.println("Department ID: " + technician.getDepartmentId());
        }
    }
}

