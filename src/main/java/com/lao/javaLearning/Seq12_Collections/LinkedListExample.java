package com.lao.javaLearning.Seq12_Collections;

import java.util.LinkedList;

public class LinkedListExample {

    // Linked list is implemented using doubly linked list. This is best suited for insertion and deletion.
    // Unlike Arraylist this is not best suited for retrieving the data
    // All the collections implements Serializable and Cloneable interface
    // Linkedlist also implements those interfaces but not Random Access Interface


    //maintains insertion order
    // allows duplicates
    public static void main(String[] args) {

        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(2);
        linkedList.add(3);
        linkedList.add(4);
        linkedList.add(4);

        System.out.println(linkedList);

        // Add an element to the first position
        linkedList.addFirst(1);
        System.out.println(linkedList);

        // Add an element to the last position
        linkedList.addLast(5);
        System.out.println(linkedList);

        // Get the first value
        System.out.println("First value: " + linkedList.getFirst());

        // Get the first value using index position
        System.out.println(linkedList.get(0));

        System.out.println("Remove first: " + linkedList.removeFirst()); //here it returns the removed element
        System.out.println(linkedList);

        System.out.println("Remove last: " + linkedList.removeLast());
        System.out.println(linkedList);

        // poll and pollFirst methods removes the first element in the list
        System.out.println("Poll first: " + linkedList.poll());
        System.out.println(linkedList);


        // pollLast removes the last element from the list
        System.out.println("Poll last: " + linkedList.pollLast());
        System.out.println(linkedList);

        //Adding
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        linkedList.add(4);
        linkedList.add(5);
        linkedList.add(6);

        //removeFirstOccurrence
        System.out.println(linkedList.removeFirstOccurrence(2));
        System.out.println("After removing first occurrence of 2: " + linkedList);

        System.out.println(linkedList.removeLastOccurrence(6));
        System.out.println("After removing last occurrence of 6: " + linkedList);

        System.out.println("-----------------------------------------------------------------");

        // Iteration
        // using for each and iterator

    }
}
