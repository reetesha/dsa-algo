package com.leetcode;

public class ClaimbStairs {
    public int climbStairs(int n) {
        int one=1, two=1;
        for(int i=0;i<n-1;i++){
            int temp=one;
            one=one+two;
            two=temp;
        }
    return one;
    }

    public int minCostClimbingStairs(int[] cost) {
        if(cost.length==1) return cost[0];
        int dp1=0, dp2=0, dp3;
        for(int i=0;i<cost.length;i++){
            dp3=cost[i]+ Math.min(dp1, dp2);
            dp1=dp2;
            dp2=dp3;
        }
        return Math.min(dp1, dp2);

        /*        if(cost.length==0) return 0;
        if(cost.length==1) return cost[0];
        int n = cost.length;
        int minCost=0;
        int curr=0;

        while(curr<n-1){

            if(n==3){
                if( (curr+2)>= n){
                    return minCost;
                }
                if( (cost[curr]+cost[curr+2]) > cost[curr+1]){
                    curr=curr+1;
                    minCost=cost[curr];
                }
            }
            else {
                if(cost[curr]<cost[curr+1]){
                    minCost = minCost+ cost[curr];
                    curr++;
                }
                else{
                    minCost = minCost+ cost[curr+1];
                    curr= curr+2;
                }
            }


        }
        return minCost;*/
    }
    public static void main(StringAlgo[] args) {
        ClaimbStairs claimbStairs = new ClaimbStairs();
        int cost[] = {1,100,1,1,1,100,1,1,100,1};
        //int cost[] = {0,1,2,2};
        System.out.println(claimbStairs.minCostClimbingStairs(cost));
    }
}
