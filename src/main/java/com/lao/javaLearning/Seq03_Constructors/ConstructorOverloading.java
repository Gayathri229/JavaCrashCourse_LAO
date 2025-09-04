package com.lao.javaLearning.Seq03_Constructors;

public class ConstructorOverloading {

    String draw;

    ConstructorOverloading() {
        System.out.println("Drawing object created");
    }

    ConstructorOverloading(String toDraw){
        draw = toDraw;
        System.out.println("Drawing "+ draw);
    }

    public static void main(String[] args) {
        ConstructorOverloading object = new ConstructorOverloading();
        ConstructorOverloading object2 = new ConstructorOverloading("Circle");
    }
}
