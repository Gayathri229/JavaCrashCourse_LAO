package com.lao.javaLearning.Seq11_ExceptionHandling;

public class MultipleTryCatchExample {

    public static void main(String[] args) {

        try {
            int number1 = 1;
            int number2 = 0;
            int result = number1/number2;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Don't divide a number by 0");
        } catch (NullPointerException e){
            System.out.println("This is due to null pointer Exception");
        } catch (Exception e) {
            System.out.println("Drink a lemon juice");
        }
    }
}
