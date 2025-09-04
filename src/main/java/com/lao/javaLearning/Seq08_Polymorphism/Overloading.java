package com.lao.javaLearning.Seq08_Polymorphism;

public class Overloading {

    public int add(int a, int b) {
        return a+b;
    }

    public int add(int a, int b, int c){
        return a+b+c;
    }

    public float add(float a, float b){
        return a+b;
    }

    //below 2 methods are valid overloading, because parameter types and order are different
    public float add(int a, float b) {
        return a+b;
    }

    public float add(float a, int b) {
        return a+b;
    }


    public static void main(String[] args) {

        Overloading object = new Overloading();
        object.add(1,2);
        object.add(5.1f, 2.2f);
    }
}
