package com.lao.javaLearning.Seq10_Strings;

public class StringCreation {

    public static void main(String[] args) {
        //String literal
        String str = "Agni";
        String str1 = "Agni";

        //String object
        String str2 = new String("Gai");


        //String is immutable
        String name = "Arul";
        name = "Riya";

        //here Arul doesn't get overridden by Riya, instead another name Riya is created and name variable/reference
        // points to that String


    }
}
