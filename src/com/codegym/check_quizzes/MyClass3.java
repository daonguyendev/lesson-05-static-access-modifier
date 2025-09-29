package com.codegym.check_quizzes;

class MyClass3 {
    void method(int[] x) {
        x[0] = 5;
        x[1] = 5;
    }

    public static void main(String[] args) {
        MyClass3 o = new MyClass3();
        int[] x = { 1, 1 };
        o.method(x);
        System.out.printf("x=%d, y=%d", x[0], x[1]);
    }
}
