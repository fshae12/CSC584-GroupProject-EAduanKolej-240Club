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
public class TechnicianBean implements Serializable{
    private int technicianId;
    private String technicianName;
    private String technicianPhoneNo;
    private String technicianEmail;
    private String technicianPassword;
    private int departmentId;
    
    public TechnicianBean() {
    }

    public TechnicianBean(int technicianId, String technicianName, String technicianPhoneNo, String technicianEmail, String technicianPassword, int departmentId) {
        this.technicianId = technicianId;
        this.technicianName = technicianName;
        this.technicianPhoneNo = technicianPhoneNo;
        this.technicianEmail = technicianEmail;
        this.technicianPassword = technicianPassword;
        this.departmentId = departmentId;
    }

    public int getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(int technicianId) {
        this.technicianId = technicianId;
    }

    public String getTechnicianName() {
        return technicianName;
    }

    public void setTechnicianName(String technicianName) {
        this.technicianName = technicianName;
    }

    public String getTechnicianPhoneNo() {
        return technicianPhoneNo;
    }

    public void setTechnicianPhoneNo(String technicianPhoneNo) {
        this.technicianPhoneNo = technicianPhoneNo;
    }

    public String getTechnicianEmail() {
        return technicianEmail;
    }

    public void setTechnicianEmail(String technicianEmail) {
        this.technicianEmail = technicianEmail;
    }

    public String getTechnicianPassword() {
        return technicianPassword;
    }

    public void setTechnicianPassword(String technicianPassword) {
        this.technicianPassword = technicianPassword;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }
    
}
