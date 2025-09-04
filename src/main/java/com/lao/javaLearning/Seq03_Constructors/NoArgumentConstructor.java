package com.lao.javaLearning.Seq03_Constructors;

public class NoArgumentConstructor {


    int employeeId;
    String employeeName;

    // Non parametrized constructor
    NoArgumentConstructor() {
        employeeId = 1;
        employeeName = "Gai";
        System.out.println("Object is created");
    }

    public static void main(String[] args) {
        NoArgumentConstructor object = new NoArgumentConstructor();
    }
}

