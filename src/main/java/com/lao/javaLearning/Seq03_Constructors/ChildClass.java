package com.lao.javaLearning.Seq03_Constructors;

public class ChildClass extends ParentClass {

    ChildClass() {
//        super();
        System.out.println("Child class constructor");
    }

    //whenever inheritance comes into picture, always the Parent class constructor gets executed first and then
    //only the Child class constructor is called. i.e. super() keyword is called invisibly in this case

    public static void main(String[] args) {
        ChildClass child = new ChildClass();
    }
}
