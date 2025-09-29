package com.codegym.access_modifier.package_b;

import com.codegym.access_modifier.package_a.Student;

public class StudentManagement2 {
    
    public static void main(String[] args) {
        Student sB = new Student(2, "Binh", 18, "0901237856");
        // String studentBPhone = sB.phone; // error because phone property is default

        int studentAge = sB.age;
        System.out.println(studentAge);
    }
}
