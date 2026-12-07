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
public class StudentBean implements Serializable{
    private int studentId;
    private String studentName;
    private String matrikNo;
    private String studentPhoneNo;
    private String studentEmail;
    private String studentPassword;
    private int roomId;
    
    public StudentBean() {
        
    }

    public StudentBean(int studentId, String studentName, String matrikNo, String studentPhoneNo, String studentEmail, String studentPassword, int roomId) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.matrikNo = matrikNo;
        this.studentPhoneNo = studentPhoneNo;
        this.studentEmail = studentEmail;
        this.studentPassword = studentPassword;
        this.roomId = roomId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getMatrikNo() {
        return matrikNo;
    }

    public void setMatrikNo(String matrikNo) {
        this.matrikNo = matrikNo;
    }
    

    public String getStudentPhoneNo() {
        return studentPhoneNo;
    }

    public void setStudentPhoneNo(String studentPhoneNo) {
        this.studentPhoneNo = studentPhoneNo;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public String getStudentPassword() {
        return studentPassword;
    }

    public void setStudentPassword(String studentPassword) {
        this.studentPassword = studentPassword;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }
    
}
