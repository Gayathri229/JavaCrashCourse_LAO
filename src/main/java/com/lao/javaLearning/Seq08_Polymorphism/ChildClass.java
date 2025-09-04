package com.lao.javaLearning.Seq08_Polymorphism;

public class ChildClass extends ParentClass{

    public void marriage() {
        System.out.println("Love marriage!!!");
    }

    //overloaded method
    public void beliefs(String athiesm) {
        System.out.println("No God");
    }

    public static void main(String[] args) {

        ParentClass object = new ChildClass();
        object.properties();
        object.marriage();

        ChildClass child = new ChildClass();
        child.beliefs("skeas"); // overloading in Inheritance

//       Explanation
        // Overloading always sees only the Reference type i.e. ParentClass object (the left side of object creation)here
        // and not the actual object i.e. ChildClass.

        // Actual object is checked for Overriding only

    }
}
