package com.codegym.constructor_keyword;

public class Cat extends Animal {
    int id;
    int age;

    public Cat(int id, String name, int age) {
        this(name, age);
    }

    public Cat(String name, int age) {
        // super();
        super(name);
        this.age = age;
    }
}
