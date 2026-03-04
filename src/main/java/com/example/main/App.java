package com.example.main;

import com.example.dao.StudentDao;
import com.example.entity.Student;

public class App {
    public static void main(String[] args) {

        StudentDao dao = new StudentDao();

        // Create first student
        Student student1 = new Student();
        student1.setName("Durga");
        student1.setEmail("durga@example.com");
        Integer id1 = dao.insertStudent(student1);
        System.out.println("Inserted Student 1 ID: " + id1);

        // Create second student
        Student student2 = new Student();
        student2.setName("Lakshmi");
        student2.setEmail("lakshmi@example.com");
        Integer id2 = dao.insertStudent(student2);
        System.out.println("Inserted Student 2 ID: " + id2);

        // Update email of first student
        boolean updated = dao.updateStudentEmail(id1, "durga_new@example.com");
        if (updated) {
            System.out.println("Updated Student 1: " + dao.getStudentById(id1));
        } else {
            System.out.println("Failed to update Student 1");
        }

        // Delete second student
        boolean deleted = dao.deleteStudent(id2);
        if (deleted) {
            System.out.println("Deleted Student 2 with ID: " + id2);
        } else {
            System.out.println("Failed to delete Student 2");
        }

        // Final fetch to check remaining students
        System.out.println("Remaining Student 1: " + dao.getStudentById(id1));
        System.out.println("Remaining Student 2 (should be null): " + dao.getStudentById(id2));

        // Shutdown Hibernate
        System.out.println("Shutting down Hibernate.");
        com.example.util.HibernateUtil.shutdown();
    }
}
