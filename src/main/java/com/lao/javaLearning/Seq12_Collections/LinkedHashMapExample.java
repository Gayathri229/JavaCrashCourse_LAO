package com.lao.javaLearning.Seq12_Collections;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class LinkedHashMapExample {
    public static void main(String[] args) {

        LinkedHashMap<String, String> heros = new LinkedHashMap<>();
        heros.put("Iron Man", "Tony Stark");
        heros.put("Bat Man", "Bruce Wayne");
        heros.put("Super Man", "Clark");
        heros.put(null, "power star");

        System.out.println("Insertion Order Maintained: " + heros);

        HashMap<String, String> hashMapHeros = new HashMap<>();
        hashMapHeros.put("Iron Man", "Tony Stark");
        hashMapHeros.put("Bat Man", "Bruce Wayne");
        hashMapHeros.put("Super Man", "Clark");

        System.out.println("Insertion Order NOT Maintained in HashMap: " + hashMapHeros);

    }
}
