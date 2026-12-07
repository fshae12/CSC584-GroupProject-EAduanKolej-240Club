/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.eaduan.model;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 *
 * @author PC
 */
public class TicketBean implements Serializable {
    private int ticketId;
    private String title;
    private String description;
    private Timestamp dateCreate;
    private Timestamp dateSolve;
    private int studentId;
    private int categoryId;
    private Integer technicianId;
    private int statusId;
    
    public TicketBean() {
        
    }

    public TicketBean(int ticketId, String title, String description, Timestamp dateCreate, Timestamp dateSolve, int studentId, int categoryId, Integer technicianId, int statusId) {
        this.ticketId = ticketId;
        this.title = title;
        this.description = description;
        this.dateCreate = dateCreate;
        this.dateSolve = dateSolve;
        this.studentId = studentId;
        this.categoryId = categoryId;
        this.technicianId = technicianId;
        this.statusId = statusId;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Timestamp getDateCreate() {
        return dateCreate;
    }

    public void setDateCreate(Timestamp dateCreate) {
        this.dateCreate = dateCreate;
    }

    public Timestamp getDateSolve() {
        return dateSolve;
    }

    public void setDateSolve(Timestamp dateSolve) {
        this.dateSolve = dateSolve;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public Integer getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(Integer technicianId) {
        this.technicianId = technicianId;
    }

    public int getStatusId() {
        return statusId;
    }

    public void setStatusId(int statusId) {
        this.statusId = statusId;
    }
    
}
