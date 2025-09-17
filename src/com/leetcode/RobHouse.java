package com.leetcode;

public class RobHouse {
    public int rob(int[] nums) {
        if (nums.length == 1) return nums[0];

        int maxProfit = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            if(i==2) {
                nums[i] += nums[i - 2];
            }
            else {
                nums[i]+= Math.max(nums[i - 2], nums[i - 3]);
            }
            maxProfit = Math.max(maxProfit, nums[i]);
        }
        return maxProfit;
    }
    public static void main(StringAlgo[] args) {
        System.out.println(new RobHouse().rob(new int[]{0}));
    }
}
