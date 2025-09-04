package com.lao.javaLearning.Seq12_Collections;

import java.util.Set;
import java.util.LinkedHashSet;

public class LinkedHashSetExample {

    /*
    MAINTAINS insertion order
    Doesn't allow Duplicates
    Non-synchronized
    Underlying DS HashTable + LinkedList
    Can Insert Heterogeneous Objects (If Generics not used)
    NULL elements are allowed
    Data stored based on HashCode, so Search is very effective
    Fill Ratio - 75%
    Default Capacity - 16
    */

    public static void main(String[] args) {
        Set linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(1);
        linkedHashSet.add("A");
        linkedHashSet.add("B");
        linkedHashSet.add("C");
        linkedHashSet.add("10");
        linkedHashSet.remove("10");

        System.out.println("Insertion order preserved in LinkedHashSet: " + linkedHashSet);
        System.out.println("Size: " + linkedHashSet.size());







    }
}
