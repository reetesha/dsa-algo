package com.leetcode.medium;

import java.util.Stack;

public class MinStack {
    Stack<Integer> stack;
    Stack<Integer> mStack;

    public MinStack() {
        this.stack = new Stack<>();
        this.mStack = new Stack<>();
    }

    public void push(int val) {
        stack.push(val);

        if(mStack.isEmpty() || val<= mStack.peek()){
            mStack.push(val);
        }

    }

    public void pop() {
        int popVal = stack.pop();
        if(mStack.peek() == popVal){
            mStack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return mStack.peek();
    }

    public static void main(String arg[]){
        MinStack minStack = new MinStack();
        minStack.push(2147483646);//"push"
        System.out.println("push");
        minStack.push(2147483646);//"push"
        System.out.println("push");
        minStack.push(2147483647);//"push"
        System.out.println("push");
        System.out.println("top="+minStack.top());//top
        minStack.pop();//pop
        System.out.println("pop");
        System.out.println("getMin="+minStack.getMin());//getMin
        minStack.pop();//pop
        System.out.println("pop");
        System.out.println("getMin="+minStack.getMin());//getMin
        minStack.pop();//pop
        System.out.println("pop");
        minStack.push( 2147483647);//push
        System.out.println("push");
        System.out.println("top="+minStack.top());//top
        System.out.println("getMin="+minStack.getMin());//getMin
        minStack.push(-2147483648);//push
        System.out.println("push");
        System.out.println("top="+minStack.top());//top
        System.out.println("getMin="+minStack.getMin());//getMin
        minStack.pop();//pop
        System.out.println("pop");
        System.out.println("getMin="+minStack.getMin());//



    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */