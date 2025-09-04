package com.lao.javaLearning.Seq03_Constructors;

public class DefaultConstructorExample {

    String studentName;
    int rollNo;
    Integer serialNo;

    public static void main(String[] args) {
        DefaultConstructorExample constructor = new DefaultConstructorExample();

        System.out.println(constructor.studentName); // null
        System.out.println(constructor.rollNo); // 0. if Integer type(i.e. wrapper class), prints null
        System.out.println(constructor.serialNo); // null (due to wrapper class - Integer)

    }
}
