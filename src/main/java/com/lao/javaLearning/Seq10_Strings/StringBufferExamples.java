package com.lao.javaLearning.Seq10_Strings;

public class StringBufferExamples {
    public static void main(String[] args) {

        String name = "Arya";
        System.out.println("Appending a name to original string: " + name.concat("Prasath"));
        System.out.println("Original name: " + name);

        StringBuffer name1 = new StringBuffer("Riya");
        System.out.println("Appending a name to original string: " + name1.append("Prasath"));
        System.out.println("Original name: " + name1);


        //StringBuffer Methods
        //Reverse
        System.out.println(name1.reverse());

        //Replace
        StringBuffer replaceString = new StringBuffer("Gaya");
        System.out.println(replaceString.replace(0,3,"Gaai")); // end index exclusive

        //delete
        StringBuffer deleteString = new StringBuffer("xyzRiya");
        System.out.println(deleteString.delete(0,3)); //end index exclusive

        //Insert
        StringBuffer insertString = new StringBuffer("Moni");
        System.out.println(insertString.insert(4, "sha"));
        //Rule: maximum allowed index = length of the string (for insertion at the end)

        //capacity
        System.out.println(insertString.capacity());
        // returns how many characters can be stored in a Buffer object
        // by default the capacity is 20


        //Like string we have charAt, substring, length methods as well

        //String Builder has the same methods as String Buffer
    }
}
