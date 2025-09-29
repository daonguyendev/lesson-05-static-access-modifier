package com.codegym.access_modifier.package_a;

public class StudentManagement {
    
    public static void main(String[] args) {
        Student sA = new Student(1, "An", 18, "0901234567");
        // String studentName = sA.name; // error because name property is private

        String studentPhone = sA.phone;
        System.out.println(studentPhone);
    }
}
