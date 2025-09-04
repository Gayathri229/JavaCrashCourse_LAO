package com.lao.javaLearning.Seq11_ExceptionHandling;

public class CheckedExceptionExample {
    //Exceptions which are indicated during compile time are known as Checked Exception or Compile Time Exception

    static String name = "Duckling";

    public static void main(String[] args) {
        System.out.println(name);
        //compile time error/checked exception because cannot access non-static variable inside a static method
    }

}
