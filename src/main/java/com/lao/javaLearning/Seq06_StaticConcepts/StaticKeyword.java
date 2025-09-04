package com.lao.javaLearning.Seq06_StaticConcepts;

public class StaticKeyword {

    static {
        System.out.println("First static block");
    }

    static {
        System.out.println("Second static block");
    }

    public static void method() {
//        method1(); --> not possible
        System.out.println("Static method");
    }

    public void method1() {
        method(); //static method can be called inside non-static method
    }


    public static void main(String[] args) {
        StaticKeyword.method();
    }
}
