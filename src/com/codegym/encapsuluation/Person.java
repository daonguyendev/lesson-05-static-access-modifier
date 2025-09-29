package com.codegym.encapsuluation;

public class Person {
    public int id;
    public String name;
    private int age;
    
    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        if (age <= 0) {
            System.out.println("Invalid age!");
        } else {
            this.age = age;
        }
    }

    @Override
    public String toString() {
        return "Person [id=" + id + ", name=" + name + ", age=" + age + "]";
    }
}
