package com.lao.javaLearning.Seq12_Collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {
        HashMap<Integer, String> employeeMap = new HashMap<>();
        employeeMap.put(1, "Agni");
        employeeMap.put(2, "Riya");
        employeeMap.put(3, "Arya");
        employeeMap.put(4, "Munima");
        employeeMap.put(5, "Magizh");

        System.out.println("Employee Map: " + employeeMap);

        // to make a copy of the existing map
        Map<Integer, String> duplicateMap = new HashMap<>();
        duplicateMap.putAll(employeeMap);

        System.out.println("Duplicate Map: " + duplicateMap);

        // to clear the map contents
        duplicateMap.clear();
        System.out.println("After clearing duplicate map: " + duplicateMap);

        // to check if a key is present or not in a Map
        System.out.println("Does this map has Key 1: " + employeeMap.containsKey(1));

        // to check if a value is present or not in a Map
        System.out.println("Does this map has Value Munima: " + employeeMap.containsValue("Munima"));

        //Clone the map
        System.out.println("Cloned map: " + employeeMap.clone());

        //check if the map is empty or not
        System.out.println("Is Empty?: " + employeeMap.isEmpty());

        // Fetch the set of Keys in the Map
        //Note: It's KeySet, not KeyList because Set won't allow duplicates and Keys should be Unique!
        System.out.println("Key Set: " + employeeMap.keySet());

        //Fetch a value
        System.out.println("Get a Value: " + employeeMap.get(1));

        //Fetch all values
        System.out.println("Get All Values: " + employeeMap.values());

        // Entry Set - Fetches each entry i.e. one key value pair = one entry
        System.out.println("Entries: " + employeeMap.entrySet());

        //Iteration using EntrySet
        for(Map.Entry<Integer, String> entry : employeeMap.entrySet())
            System.out.println(entry.getKey() +" "+ entry.getValue());

    }
}
