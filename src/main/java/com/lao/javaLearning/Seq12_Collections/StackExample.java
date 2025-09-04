package com.lao.javaLearning.Seq12_Collections;

import java.util.Stack;

public class StackExample {

    // Stack - Legacy Class
    public static void main(String[] args) {
        Stack<String> stack = new Stack<String>();

        // to insert an element
        stack.push("A");
        stack.push("B");
        stack.push("C");

        System.out.println(stack);

        // to remove the last inserted element - LIFO principle
        stack.pop();
        System.out.println(stack);

        // to get the top element
        System.out.println(stack.peek()); //prints "B"

        // search returns the offset value. Offset is the position counted from the top
        System.out.println("Searching the element A: " + stack.search("A"));

        // if the element is not present then it returns -1
        System.out.println("Searching the element x: " + stack.search("x"));






    }
}
