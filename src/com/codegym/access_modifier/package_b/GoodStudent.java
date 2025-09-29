package com.codegym.access_modifier.package_b;

import com.codegym.access_modifier.package_a.Student;

public class GoodStudent extends Student {
    private String major;

    public GoodStudent(int id, String name, int age, String phone, String major) {
        super(id, name, age, phone);
        this.major = major;
    }

    public static void main(String[] args) {
        GoodStudent sC = new GoodStudent(3, "Cuong", 18, 
                                        "090213423", "Programming");
        String studentName = sC.name;
        System.out.println(studentName);
    }
    
}
