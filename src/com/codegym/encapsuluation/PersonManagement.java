package com.codegym.encapsuluation;

public class PersonManagement {
    
    public static void main(String[] args) {
        Person p1 = new Person(1, "Nam", 18);
        System.out.println(p1);
        System.out.println(p1.getAge());

        // p1.age = -18;
        p1.setAge(-18);
        System.out.println(p1);

        p1.setAge(19);
        System.out.println(p1);

        Person p2 = new Person(1, "Binh", 20);
        System.out.println(p2.getAge());
    }
}
