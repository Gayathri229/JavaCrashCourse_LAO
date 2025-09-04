package com.lao.javaLearning.Seq04_conditionalStatements;

public class ifElse {

    boolean isCupEmpty = false;
    //boolean default value is false

    public static void main(String[] args) {
        ifElse coffee = new ifElse();

        if(coffee.isCupEmpty)
            System.out.println("Fill the cup");
        else
            System.out.println("Drink the coffee");
    }
}
