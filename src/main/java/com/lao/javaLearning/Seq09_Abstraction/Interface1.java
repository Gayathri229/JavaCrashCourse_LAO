package com.lao.javaLearning.Seq09_Abstraction;

public interface Interface1 extends Interface2, Interface3 {

    String project = "crash course"; // variables are public, static and final by default in an Interface

    public void method1(); // methods in interface are public and abstract by default
    public void method2();

    static void m1() {
        System.out.println("ad");
    }

//    default void show() {
//        log("gfdssdf");
//    }
//
//    private static void log(String msg) {
//        System.out.println(msg);
//    }
}
