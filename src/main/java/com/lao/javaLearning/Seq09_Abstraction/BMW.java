package com.lao.javaLearning.Seq09_Abstraction;

public class BMW extends Car implements Interface1, Interface2 {

    @Override
    public void engineSecret() {
        System.out.println("BMW Engine secret");
    }

    @Override
    public void companyVault() {
        System.out.println("BMW Company vault");
    }

    public void method1() {
        System.out.println("Interface method 1");
    }

    public void method2() {
        System.out.println("Interface method 2");
    }

    public static void main(String[] args) {
        Car bmw = new BMW();
        bmw.engineSecret();
        bmw.companyVault();
    }
}
