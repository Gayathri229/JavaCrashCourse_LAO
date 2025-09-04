package com.lao.javaLearning.Seq06_StaticConcepts;

public class StaticVariables {

    static int accountBalance;
    String accountHolder;


    public static void main(String[] args) {

        accountBalance = 1000;

        StaticVariables testObject = new StaticVariables();
        testObject.test();

//        StaticVariables object1 = new StaticVariables();
//        object1.accountBalance = 1000;
//        object1.accountHolder = "Arul";
//
//        StaticVariables object2 = new StaticVariables();
//        object2.accountBalance = 2000;
//        object2.accountHolder = "Agni";
//
//        System.out.println(object1.accountBalance); //2000
//        System.out.println(object1.accountHolder); // Arul
//        System.out.println(object2.accountBalance); // 2000 - as static variables belongs to class, not objects
//        System.out.println(object2.accountHolder); //Agni

    }

    public void test() {
        accountHolder = "Ria";
    }
}
