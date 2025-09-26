package com.codegym.static_keyword;

public class Student {
    static String CENTER_NAME = "CodeGym";

    int id;
    String name;

    static String getYear() {
        return "2025";
    }

    String getCourseName() {
        return "Java Bootcamp";
    }
}
