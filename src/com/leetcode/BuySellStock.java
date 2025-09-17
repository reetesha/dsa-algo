package com.leetcode;

public class BuySellStock {
    public int maxProfit(int[] prices) {
    int l=0,r=1, maxProfit = 0,profit = 0;
    if(prices.length==0) return 0;
    while(r<prices.length-1){
        if(prices[l]<prices[r]){
            profit = Math.max((prices[r]-prices[l]),0);
            maxProfit = Math.max(maxProfit,profit);
        }
        else{
            l=r;
        }
        r=r+1;
    }
    return maxProfit;

    }
    public static void main(StringAlgo[] args) {
        BuySellStock buySellStock = new BuySellStock();
        //System.out.println(buySellStock.maxProfit(new int[]{7, 1, 5, 3, 6, 4}));
        System.out.println(buySellStock.maxProfit(new int[]{7,6,4,3,1}));
    }
}
