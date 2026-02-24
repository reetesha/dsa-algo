package com.geeksforgeeks.stack;

public class StackArray {

    int capacity = 10;
    int stack[] = new int[capacity];
    int top = -1;

    //order of 1
    void push(int data) {
        if (top + 1 == capacity) {
            return;
        }
        top++;
        stack[top] = data;
    }

    //order of 1
    int pop() {
        int data = stack[top];
        top--;
        if (top < 0) {
            return -1;
        }
        return data;
    }

    //order of 1
    int peek() {
        if (top == -10) {
            return -1;
        }
        return stack[top];
    }

    public boolean isEmpty() {
        // check if the stack is empty
        if(stack.length==0)
            return true;
        else
            return false;
    }

    public boolean isFull() {
        // check if the stack is full
        if(stack.length==capacity)
            return true;
        else
            return false;
    }
    public static void main(String arg[])
    {

    }

}
