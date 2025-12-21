package com.lao.javaLearning.Seq12_Collections;

import java.util.TreeMap;

public class TreeMapExample {
    public static void main(String[] args) {

        TreeMap<String, String> placesInTrichy = new TreeMap<>();
        placesInTrichy.put("Thiruverumbur", "Trichy");
        placesInTrichy.put("SriRangam", "Trichy");
        placesInTrichy.put("Palakkarai", "Trichy");
        placesInTrichy.put("Kallukuzhi", "Trichy");

        System.out.println(placesInTrichy);

        // Duplicate Keys - values get overridden with the last given value
        placesInTrichy.put("Trichy", "TVS Toll Gate");
        placesInTrichy.put("Trichy", "Melaputhur");

        System.out.println(placesInTrichy);

//        placesInTrichy.put(null, "Melaputhur"); // NULL key not allowed in TreeMap. Throws Null Pointer Exception.



    }
}
