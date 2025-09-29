package com.codegym.check_quizzes;

public class MyClass1 {
    static public int X = 2;

    public static void main(String[] args) {
        MyClass1 o1 = new MyClass1();
        MyClass1 o2 = new MyClass1();
        o2.X = 5;
        System.out.printf("x=%d, y=%d, z=%d", o1.X, o2.X, MyClass1.X);
    }
}
