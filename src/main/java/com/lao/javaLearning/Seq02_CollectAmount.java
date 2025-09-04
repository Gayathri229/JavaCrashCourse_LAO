package com.lao.javaLearning;

public class Seq02_CollectAmount {

    // This class is to learn about Return types

    Integer collectedAmount = 1000;

    public Integer collectAmountAndGiveItToMe() {
        System.out.println("Daddy have collected amount "+ collectedAmount);
        return collectedAmount;
    }


    public static void main(String[] args) {
        Seq02_CollectAmount mySon = new Seq02_CollectAmount();
        Integer amount = mySon.collectAmountAndGiveItToMe();
        System.out.println("Got the amount son " + amount);
    }
}
