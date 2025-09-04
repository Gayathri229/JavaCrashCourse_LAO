package com.lao.javaLearning.Seq11_ExceptionHandling;

public class FinallyBlockExample {

    public static void main(String[] args) {

        try{
            System.out.println("Inside try block");
            System.out.println(2/0);
            System.out.println("After exception"); //this stmt won't be executed as the control will be shifted to catch block due to the exception in line 9
        }
//        catch (Exception e){
//            System.out.println("Inside catch block");}
        finally {
            System.out.println("Inside finally block");
        }
    }
}
