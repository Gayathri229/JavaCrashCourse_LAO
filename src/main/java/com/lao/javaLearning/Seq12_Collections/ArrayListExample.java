package com.lao.javaLearning.Seq12_Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ArrayListExample {

    // Array list is non-synchronized (this also means it's not thread safe). It should not be used in multi-threaded environment without explicit
    // synchronization. It throws concurrent modification exception when trying to perform write operation while
    // reading the list - Refer lines 75 to 77.
    public static void main(String[] args) {
        List<String> carCollection = new ArrayList<>();
        // maintains insertion order, can insert duplicate values
        carCollection.add("BMW");
        carCollection.add("Benz");
        carCollection.add("Bugatti");
        carCollection.add("Bugatti");
        carCollection.add("Bentley");

        System.out.println(carCollection);

        System.out.println(carCollection.get(1));
        System.out.println(carCollection.indexOf("Bentley")); // returns first occurrence
        System.out.println(carCollection.lastIndexOf("Bugatti")); // returns last occurrence

        // returns -1 if element not there
        System.out.println(carCollection.indexOf("Maruti"));

        //copying one collection to another collection
        List<String> anotherList = new ArrayList<>();
        anotherList.addAll(carCollection);
        System.out.println(anotherList);

        // deletes all elements from the list
        anotherList.clear();
        System.out.println(anotherList);

        // remove using index
        carCollection.remove(0);
        System.out.println(carCollection);
        // remove using object
        carCollection.remove("Bugatti");
        System.out.println(carCollection);

        //can insert NULL value in a array list
        carCollection.add(null);
        System.out.println(carCollection);

        // to update an existing element using index
        carCollection.set(0, "Chevrolet");
        System.out.println(carCollection);

        System.out.println(carCollection.isEmpty());

        //iterate
        for(String item : carCollection)
            System.out.println("Using for each: " + item);

        for(int i=0; i<carCollection.size(); i++)
            System.out.println("Using for loop: " + carCollection.get(i));

        System.out.println("-----------------------------------------------------");
        // LIST ITERATOR
        ListIterator<String> listIterator = carCollection.listIterator();
        while(listIterator.hasNext())
            System.out.println("List Iterator: " + listIterator.next());

        // In LIST ITERATOR both forward and reverse traversals are possible
        while (listIterator.hasPrevious())
            System.out.println("Reverse List Iterator: " + listIterator.previous());

        System.out.println("-----------------------------------------------------");

        // In ITERATOR only forward traversal is possible
        Iterator<String> iterator = carCollection.iterator();
        while (iterator.hasNext())
            System.out.println("Iterator: " + iterator.next());

        // ConcurrentModification exception example
//        for(String item : carCollection) {
//            System.out.println("Using for each: " + item);
//            carCollection.add("TATA");
//        }


        // can store heterogeneous objects if Generics are not used. But should not be used like this. Below is just for
        // example.
        List al = new ArrayList();
        al.add("String");
        al.add(1);
        System.out.println(al);

        //Searching operation - O(1) as it implements Random Access Interface
        //Array list not efficient and should not be used for insertion and deletion
    }
}
