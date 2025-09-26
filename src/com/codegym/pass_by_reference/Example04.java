package com.codegym.pass_by_reference;

public class Example04 {
    public static void swap(Student first, Student second) {
        String temp = first.name;
        first.name = second.name;
        second.name = temp;
    }

    public static void main(String[] args) {
        Student studentA = new Student(1, "Alice", 18);
        Student studentB = new Student(2, "Bob", 18);
        System.out.println("studentA.name = " + studentA.name);
        System.out.println("studentB.name = " + studentB.name);

        swap(studentA, studentB);

        System.out.println("studentA.name = " + studentA.name);
        System.out.println("studentB.name = " + studentB.name);
    }

}
