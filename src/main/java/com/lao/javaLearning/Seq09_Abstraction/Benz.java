package com.lao.javaLearning.Seq09_Abstraction;

public class Benz extends Car {

    @Override
    public void engineSecret() {
        System.out.println("Benz Engine secret");
    }

    @Override
    public void companyVault() {
        System.out.println("Benz Company vault");
    }

    public static void main(String[] args) {
        Car benz = new Benz();
        benz.engineSecret();
        benz.companyVault();
    }
}
