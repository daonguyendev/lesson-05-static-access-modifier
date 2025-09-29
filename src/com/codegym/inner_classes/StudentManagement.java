package com.codegym.inner_classes;

public class StudentManagement {
    
    public static void main(String[] args) {
        Student sD = new Student(1, "Alice", 18);
        System.out.println(sD);

        Student.Center sDCenter = new Student.Center();
        System.out.println(sDCenter.NAME);

        Student.Course sDCourse1 = sD.new Course(1, "Java");
        System.out.println(sDCourse1);
    }
}
