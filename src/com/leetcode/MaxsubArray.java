package com.leetcode;

public class MaxsubArray {

    public int maxSubArray(int[] nums) {
        int curSub = 0,maxSub = nums[0];
        if (nums == null || nums.length == 0) return 0;
        for (int i = 0; i < nums.length; i++) {
            curSub = Math.max(0, curSub) + nums[i];
            maxSub = Math.max(maxSub, curSub);
        }

        return maxSub;
    }
    public static void main(StringAlgo[] args) {
        MaxsubArray m = new MaxsubArray();
        System.out.println(m.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));

    }
}
