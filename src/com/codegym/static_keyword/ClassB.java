package com.codegym.static_keyword;

public class ClassB {
    
    public static void main(String[] args) {
        ClassA objA = new ClassA();
        System.out.println(objA.name);

        System.out.println(ClassA.name);
    }
}
