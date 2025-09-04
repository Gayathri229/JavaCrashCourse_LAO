package com.lao.javaLearning.Seq03_Constructors;

public class ParametrizedConstructor {

    String animalName;
    String animalType;

    ParametrizedConstructor(String name, String type){
        animalName = name;
        animalType = type;
    }

    public void sayAboutAnimal() {
        System.out.println("Animal name is " + animalName + " and animal type is " + animalType);
    }

    public static void main(String[] args) {
        ParametrizedConstructor animal1 = new ParametrizedConstructor("Duck", "Omnivores");
        animal1.sayAboutAnimal();

        ParametrizedConstructor animal2 = new ParametrizedConstructor("Bear", "Omnivores");
        animal2.sayAboutAnimal();
    }
}
