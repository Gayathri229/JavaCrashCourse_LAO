package com.lao.javaLearning.Seq12_Collections;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[] args) {
        TreeSet<Integer> treeSet = new TreeSet<>();
        treeSet.add(10);
        treeSet.add(1);
        treeSet.add(2);
        treeSet.add(9);
        treeSet.add(7);
        treeSet.add(3);

        System.out.println("Elements sorted in Ascending order" + treeSet);

        //to get the first element
        System.out.println("First element: " + treeSet.first());

        // to get the last element
        System.out.println("Last element: " + treeSet.last());

        // headSet - returns values that are lesser than the mentioned value
        System.out.println("Value lesser than given value: " + treeSet.headSet(3));

        // tailSet - returns values that are equal to and greater than the mentioned value
        System.out.println("Value equal to and greater than given value: " + treeSet.tailSet(3));

        //subSet - returns the values present between the mentioned range, start value inclusive
        System.out.println("Subset values: " + treeSet.subSet(2,9));

        // comparator
        System.out.println("Comparator returns null if the sorting order is default natural order: " + treeSet.comparator());

        //higher
        System.out.println("Returns higher value than the mentioned value: " +treeSet.higher(3));

        //lower
        System.out.println("Returns lower value than the mentioned value: " +treeSet.lower(3));

        //pollFirst
        System.out.println("Retrieves and removes the first element: " + treeSet.pollFirst());

        //pollLast
        System.out.println("Retrieves and removes the last element: " + treeSet.pollLast());

        System.out.println("After polling: " + treeSet);

        // descendingSet
        System.out.println("Prints the Tree Set in descending order: " + treeSet.descendingSet());

        // iteration
        Iterator<Integer> itr = treeSet.iterator();
        while (itr.hasNext())
            System.out.println(itr.next());

        // Descending Iterator - helps with reverse traversal
        Iterator<Integer> descItr = treeSet.descendingIterator();
        System.out.println("-----------------Descending Iterator------------------");
        while (descItr.hasNext())
            System.out.println(descItr.next());
    }

}
