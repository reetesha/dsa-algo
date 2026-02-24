package com.geeksforgeeks.stack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Stack;

public class StackDSA {

    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        Stack<Integer> stack = new Stack<Integer>();
        int n = arr.length;
        ArrayList<Integer> res= new ArrayList<>(Collections.nCopies(n, 0));
        for(int i=arr.length-1;i>=0;i--){

            while(!stack.isEmpty() && stack.peek()<=arr[i]){
                stack.pop();
            }
            if(stack.isEmpty()) {
                res.set(i,-1);
            }else {
                res.set(i, stack.peek());
            }
            stack.add(arr[i]);
        }
        return res;
    }

    public int[] nextGreaterElements(int[] nums) {
        // code here
        Stack<Integer> stack = new Stack<Integer>();
        int n = nums.length;
        int [] res= new int[n];
        for(int i=2*n-1;i>=0;i--){
            int curr=  nums[i % n];
            while(!stack.isEmpty() && stack.peek()<=curr){
                stack.pop();
            }
            if(i<n){
                if(stack.isEmpty()) {
                    res[i]=-1;
                }else {
                    res[i]=stack.peek();
                }
            }

            stack.add(curr);
        }
        return res;
    }

    public ArrayList<Integer> calculateSpan(int[] arr) {
        // code here
        Stack<Integer> stack = new Stack<Integer>();
        ArrayList<Integer> res= new ArrayList<>(
                Collections.nCopies(arr.length, 0));

        for(int i=0;i<arr.length;i++){
            while(!stack.isEmpty() && arr[stack.peek()] <= arr[i]){
                stack.pop();
            }
            if(stack.isEmpty()) {
                res.set(i, (i + 1));
            }else {
                res.set(i, (i - stack.peek()));
            }
            stack.push(i);
        }
        return res;
    }
    public static void main(String arg[]){
        //int arr[] = {150,40,50,90,120,80};
        //int arr[] = {1, 3, 2, 4};
        //int arr[] = {20, 8, 20, 1, 3};
        int arr[] = {1,2,1};
        /*for(Integer list:new StackDSA().nextLargerElement(arr)){
            System.out.println(list);
        }*/
        for(Integer list:new StackDSA().nextGreaterElements(arr)){
            System.out.println(list);
        }
        //new StackDSA().calculateSpan(arr);
    }
}
