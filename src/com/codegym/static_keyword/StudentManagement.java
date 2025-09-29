package com.codegym.static_keyword;

public class StudentManagement {
    static String programmingLanguage = "Java";
    static String project;

    public static String sayHello() {
        return "Hello World";
    }

    static {
        project = "Payment System";
    }
    
    public static void main(String[] args) {
        String centerName = Student.CENTER_NAME;
        System.out.println(centerName);

        Student sA = new Student();
        System.out.println(sA.id); // 0
        System.out.println(sA.name); // null

        String currentYear = Student.getYear();
        System.out.println(currentYear);

        Student sB = new Student();
        System.out.println(sB.getCourseName());

        sayHello();

        System.out.println(programmingLanguage);

        // this.sayHello(); // error -> cannot use this in static context
        // cannot use super in static context

        System.out.println(project);
    }
}
