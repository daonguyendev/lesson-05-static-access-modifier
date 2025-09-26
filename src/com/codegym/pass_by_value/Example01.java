package com.codegym.pass_by_value;

public class Example01 {
    
    public static void main(String[] args) {
        int a = 3;
        int b = a;
        System.out.println(a);
        System.out.println(b);

        a = 5;
        System.out.println(a);
        System.out.println(b);
    }
}
