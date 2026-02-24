package com.DP;

import java.util.HashMap;

public class Fibonacci {

    //Step 1. Recursion Brute force approach
    int fibRecurision(int n){
        if(n<=1) {
            return 1;
        }
        int result = fibRecurision(n-2) + fibRecurision(n-2);
        System.out.println("result="+result);
        System.out.println("n="+n);
        return result;
    }
    HashMap<Integer, Integer> memo = new HashMap<>();
    //Step 2. Top Down Recursion or Memoization
    int fibTopDownORMemoizatiob(int n){

        if(memo.containsKey(n)) {
            return memo.get(n);
        }
        if(n<=1) {
            return 1;
        }
        int result = fibTopDownORMemoizatiob(n-2) + fibTopDownORMemoizatiob(n-2);
        System.out.println("result="+result);
        System.out.println("n="+n);
        memo.put(n, result);
        return result;
    }

    //Step 3. bottom up  or Memoization
    int fibBottomUpTablulization(int n){

        if(n<=1) {
            return 1;
        }
        int [] dp= new int[n+1];
        dp[0]=0;
        dp[1]=1;
        for(int i=2;i<=n;i++){
            dp[i]= dp[i-1]+dp[i-2];
        }
        return dp[n];
    }

    //Step 4. fibBottomUpTablulization with space optimisation
    int fibBottomUpOptimisation(int n){

        if(n<=1) {
            return 1;
        }
        int prev2=0, prev1=1;

        for(int i=2;i<=n;i++){
            int curr= prev1+prev2;
            prev2=prev1;
            prev1=curr;
        }
        return prev1;
    }

    public static void main(String arg[]){
        System.out.println("res="+new Fibonacci().fibBottomUpOptimisation(6));
    }
}
