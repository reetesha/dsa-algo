package com.geeksforgeeks.dp;

public class CoinChange {
    int helper(int [] coins, int amount, int n){
        //base condition
        if(amount == 0 || n==0){
            return 0;
        }

        if(coins[n-1]<=amount){
            int take =  1+ helper(coins, amount-coins[n-1], n);
            int ntake =  helper(coins, amount, n-1);
            return Math.min(take,ntake);
        }else{
            int ntake =  helper(coins, amount, n-1);
            return ntake;
        }
    }
    public int coinChange(int[] coins, int amount) {
        return helper(coins, amount, coins.length);
    }
    public static void main(String arg[]){
        int coins[] = {1,2,5}, amount = 11;
        System.out.println(new CoinChange().coinChange(coins, amount));

    }
}
