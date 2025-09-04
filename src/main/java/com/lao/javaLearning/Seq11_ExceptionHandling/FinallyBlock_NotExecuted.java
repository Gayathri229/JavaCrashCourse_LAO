package com.lao.javaLearning.Seq11_ExceptionHandling;

public class FinallyBlock_NotExecuted {

    public static void main(String[] args) {

        try{
            System.out.println("Inside try block");
            System.exit(0);
            System.out.println("After exception");
        }
        catch (Exception e){
            System.out.println("Inside catch block");}
        finally {
            System.out.println("Inside finally block");
        }
    }
}
