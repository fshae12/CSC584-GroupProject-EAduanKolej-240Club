package com.eaduan.test;

import com.eaduan.dao.StudentDAO;
import com.eaduan.model.StudentBean;

public class testStudentDAO {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        StudentBean student = dao.getStudentById(5);

        if (student != null) {
            System.out.println("=== BEFORE UPDATE ===");
            System.out.println("Student ID: " + student.getStudentId());
            System.out.println("Name: " + student.getStudentName());
            System.out.println("Matrik No: " + student.getMatrikNo());
            System.out.println("Phone No: " + student.getStudentPhoneNo());
            System.out.println("Email: " + student.getStudentEmail());
            System.out.println("Room ID: " + student.getRoomId());

            student.setStudentPhoneNo("0199999999");
            String result = dao.updateStudent(student);
            System.out.println("\nUpdate Result: " + result);

            StudentBean updatedStudent = dao.getStudentById(student.getStudentId());

            if (updatedStudent != null) {
                System.out.println("\n=== AFTER UPDATE ===");
                System.out.println("Name: " + updatedStudent.getStudentName());
                System.out.println("Phone No: " + updatedStudent.getStudentPhoneNo());
            }

        } else {
            System.out.println("Student not found");
        }
    }
}