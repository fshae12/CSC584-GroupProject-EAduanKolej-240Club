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
public class CategoryBean implements Serializable{
    private int categoryId;
    private String categoryName;
    private String priorityLevel;
    private int departmentId;
    
    
    public CategoryBean() {
        
    }

    public CategoryBean(int categoryId, String categoryName, String priorityLevel, int departmentId) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.priorityLevel = priorityLevel;
        this.departmentId = departmentId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(String priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }
    
}
