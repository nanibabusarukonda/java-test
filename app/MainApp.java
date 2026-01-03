package com.college.app;

import java.util.Scanner;
import com.college.model.Student;
import com.college.service.StudentService;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Contact Number: ");
        long contact = sc.nextLong();
        sc.nextLine();

        System.out.print("Enter Student Id: ");
        String studentId = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();
        
        System.out.print("Enter Course Name: ");
        String courseName = sc.nextLine();

        System.out.print("Enter Course Fee: ");
        double fee = sc.nextDouble();

        double discountPercent = 0;
        if (department.equals("IT")) {
            discountPercent = 10;
        }

        Student student = new Student(studentId, department, courseName);
        student.setName(name);
        student.setAge(age);
        student.setContactNumber(contact);

        StudentService service = new StudentService();
        double finalFee = service.calculateDiscountedFee(fee, discountPercent, department);
        double discount = fee - finalFee;

        System.out.println( "Student Details");
        student.displayStudentDetails();
        System.out.println("Original Fee: " + fee);
        System.out.println("Discount Applied: " + discount);
        System.out.println("Final Payable Fee: " + finalFee);

        sc.close();
    }
}