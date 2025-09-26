package com.codegym.pass_by_reference;

public class Example03 {

    public static void main(String[] args) {
        Student sA = new Student(1, "Alice", 18);
        Student sB = sA;
        System.out.println(sA);
        System.out.println(sB);

        sA.name = "Bob";
        System.out.println(sA);
        System.out.println(sB);
    }
}
