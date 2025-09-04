package com.lao.javaLearning.Seq10_Strings;

public class StringMethods {

    public static void main(String[] args) {
        String name = "Gayathri";

        //returns character value for the particular index
        System.out.println(name.charAt(1));

        //returns string length
        System.out.println(name.length());

        //checks the equality of the string with the given object
        System.out.println(name.equals("Gaai"));

        //checks the equality of the string with the given object without case sensitivity
        System.out.println(name.equalsIgnoreCase("GAYATHRI"));

        //checks if the string is empty or not
        System.out.println(name.isEmpty());

        // returns true or false based on the given value is present or not
        System.out.println(name.contains("G"));

        // returns the substring from index 1 to last index
        System.out.println(name.substring(1));

        // returns the substring from index 1 to 2 (last index not included)
        System.out.println(name.substring(1,3));

        // concats the string to the given string
        System.out.println(name.concat("Arumugam"));

        // replaces the existing char with the given char
        System.out.println(name.replace("a", "A"));
        // replaces the existing string with the given string
        System.out.println(name.replace("Gaya", "Gaai"));

        // find the position of the char in the string
        System.out.println(name.indexOf("a"));

        // finds the character from the specified index position (index inclusive)
        System.out.println(name.indexOf("a", 2));

        // finds the substring from the specified index position
        System.out.println(name.indexOf("yat", 1));

        // removes leading and trailing spaces
        System.out.println(name.trim());

        // convert given data type to string
        System.out.println(String.valueOf(30));

        String uppercase = "GAYATHRI";
        System.out.println(uppercase.toLowerCase());

        String lowercase = "Gayathri";
        System.out.println(lowercase.toUpperCase());

        // returns the joined string with the given delimiter (introduced in java 8)
        System.out.println(String.join("-", "Learn", "Automation", "Online"));
        System.out.println(String.join("/", "22", "09", "1999"));

        String sentence = "Am, I, teaching, good?";
        String[] result = sentence.split(",");
        for(String str : result)
            System.out.println(str);

    }
}
