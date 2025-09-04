package com.lao.javaLearning.Seq07_ProtectedAccessModifier;

import com.lao.javaLearning.Seq07_Inheritance.Car;

public class Audi extends Car{

    public void show() {
        System.out.println(wheels);
    }

    public static void main(String[] args) {
        Audi audi = new Audi();
        audi.show();
    }
}
