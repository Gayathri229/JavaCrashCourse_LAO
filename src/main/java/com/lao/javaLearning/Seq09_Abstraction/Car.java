package com.lao.javaLearning.Seq09_Abstraction;

public abstract class Car {

    public abstract void engineSecret();
    public abstract void companyVault();

    public void concreteMethod() {
        System.out.println("Abstract classes can have concrete methods");
    }

}
