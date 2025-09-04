package com.lao.javaLearning.Seq11_ExceptionHandling;

public class SingleTryCatchExample {

    public static void main(String[] args) {

        try {
            int number1 = 1;
            int number2 = 0;
            int result = number1/number2;
            System.out.println(result);
        } catch (Exception e) {
            System.out.println("Drink a lemon juice");
        }
    }
}
