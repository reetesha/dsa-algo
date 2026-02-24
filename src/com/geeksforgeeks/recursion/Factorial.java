package com.geeksforgeeks.recursion;

public class Factorial {
    int fact(int n){
        if(n==1){
            return n;
        }
        int sans= fact(n-1);
        int ans = n*sans;
        return ans;

    }
    public static void main(String arg[]){
        System.out.println(new Factorial().fact(5));
    }
}
