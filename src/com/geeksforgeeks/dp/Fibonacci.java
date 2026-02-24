package com.geeksforgeeks.dp;

import java.util.HashMap;

public class Fibonacci {

    //recurrsion
    int fib(int n){
        if(n<=1){
            return n;
        }
        return fib(n-1)+ fib(n-2);
    }

    //memoization: Reduce time complexity from O(2^n) to O(n).
    int fibMem(int n, HashMap<Integer, Integer> cache){
        if(n<=1){
            return n;
        }
        if(cache.containsKey(n)){
            return cache.get(n);
        }
        int ans = fibMem(n-1, cache)+ fibMem(n-2, cache);
        cache.put(n, ans);
        return ans;
    }

    //memoization using array: Reduce time complexity from O(2^n) to O(n).
    int fibMemArray(int n, int [] cache){
        if(n<=1){
            return n;
        }
        /*if(cache[n].containsKey(n)){
            return cache.get(n);
        }
        int ans = fibMem(n-1, cache)+ fibMem(n-2, cache);
        cache.put(n, ans);*/
        return -1;
    }


    public static void main(String arg[]){
        //1. Recurrsion
        //System.out.println(new Fibonacci().fib(6));
        int n=6;
        //2. memoization using hashmap
        HashMap<Integer, Integer> cache = new HashMap<Integer, Integer>();
        //System.out.println(new Fibonacci().fibMem(n, cache));

        //3. memoization using Array
        int [] cacheArr= new int [n];
        for(int i=0;i<n;i++){
            cacheArr[i]=-1;
        }

        System.out.println(new Fibonacci().fibMemArray(n, cacheArr));

    }
}
