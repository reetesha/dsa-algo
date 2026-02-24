package com.geeksforgeeks.stack;

public class StackLinkedList {
    Node top=null;
    // To Store current size of stack
    int count;

    public StackLinkedList() {
        // initially stack is empty
        top = null;
        count = 0;
    }
    //order of 1
    void push(int data) {
        Node nn = new Node(data);
        nn.next=top;
        top=nn;
        count++;
    }

    //order of 1
    int pop() {
        if (top == null) {
            return -1;
        }
        int res = top.val;
        top=top.next;
        count--;
        return top.val;
    }

    //order of 1
    int peek() {
        return top.val;
    }
    //
    boolean isEmpty() {
        return top == null;
    }

    // size of stack
    int size() {
        return count;
    }

    public static void main(String arg[]){

        StackLinkedList st = new StackLinkedList();

        // pushing elements
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);

        // popping one element
        System.out.println("Popped: " + st.pop());

        // checking top element
        System.out.println("Top element: " + st.peek());

        // checking if stack is empty
        System.out.println("Is stack empty: " + (st.isEmpty() ? "Yes" : "No"));

        // checking current size
        System.out.println("Current size: " + st.size());

    }
}

class Node{
    int val;
    Node next;
    Node(int val){
        this.val=val;
    }
}
