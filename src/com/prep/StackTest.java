package com.prep;

import java.util.*;

public class StackTest {

    public static void main(String arg[]) {
        StackTest stackTest = new StackTest();
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        stackTest.pushAndPopFromStack(list);


    }
    private static void pushAndPopFromStack(List<Integer> nums) {
        Stack<Integer> stack = new Stack<>();
        for(int num : nums){
            stack.push(num);
        }

        while(!stack.isEmpty()){
            System.out.println(stack.pop());
        }
    }
}

