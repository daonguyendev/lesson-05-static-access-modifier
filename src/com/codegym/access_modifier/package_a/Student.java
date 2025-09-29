package com.codegym.access_modifier.package_a;

public class Student {
    private int id;
    protected String name;
    public int age;
    String phone;

    public Student(int id, String name, int age, String phone) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.phone = phone;
    }

    public String getName() {
        return this.name;
    }
}
