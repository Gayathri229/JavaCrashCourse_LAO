package com.lao.javaLearning.Seq12_Collections;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetExample {


    // HashSet hs = new HashSet(); --> size - 16 and fill ratio 0.75
    // HashSet hs = new HashSet(int initialSize) --> size as declared, fill ratio 0.75(default)
    // HashSet hs = new HashSet(int initialSize, float fillRatio) --> size and fill can be declared
    // HashSet hs = new HashSet(Collection c) --> creates a HashSet for any given collection - to convert from one collection type to another

    public static void main(String[] args) {
        Set<String> hashSet = new HashSet<>();
        hashSet.add("A");
        hashSet.add("D");
        hashSet.add("E");
        hashSet.add("F");
        hashSet.add("A"); // return type of add is boolean. since A is already there it returns False
        hashSet.add(null);
        hashSet.add("G");

        // we have no control on insertion order
        System.out.println(hashSet);

        hashSet.remove(null);
        System.out.println(hashSet);

        System.out.println(hashSet.contains("A"));

        //isEmpty, addAll - to copy contents of one hashset to another, size, toArray, clear, containsAll - to compare 2 collections

        // Iteration
        // iterator, forEach
        // no listIterator here because it is used only for List

        Iterator<String> itr = hashSet.iterator();
        while (itr.hasNext())
            System.out.println(itr.next());




    }
}
