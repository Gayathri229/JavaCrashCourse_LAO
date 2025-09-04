package com.lao.javaLearning;

public class Seq01_BankAccount {

    // Data
    Long accountNumber = 1234567890l;
    String accountHolder = "Gaya";
    Integer accountBalance = 350;

    // method
    public void getBalance() {
        System.out.println(accountBalance);
    }

    public static void main(String[] args) {
        Seq01_BankAccount object = new Seq01_BankAccount();
        object.getBalance();
    }
}
