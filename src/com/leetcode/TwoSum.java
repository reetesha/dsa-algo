package com.leetcode;

import java.util.HashMap;

public class TwoSum {

    public int[] twoSum(int[] nums, int target) {
    HashMap<Integer, Integer> map = new HashMap<>();
    if(nums.length==0) return new int[0];
    if(nums.length==1) return new int[0];

    if(nums.length>0) {
        map.put(target-nums[0],0);
    }

    for (int i = 1; i < nums.length; i++) {
        if(map.containsKey(nums[i])) {
            return new int[]{map.get(nums[i]), i};
        }
        map.put(target-nums[i],i);
    }
    return new int[0];
    }
    public static void main(StringAlgo arg[]){
        //int a[]={3,3}, target=6;
        //int a[] = {2,7,11,15}, target = 9;
        int a[] = {3,2,4}, target = 6;
        TwoSum twoSum = new TwoSum();
        int res[]=twoSum.twoSum(a, target);
        System.out.println("result="+res[0]+","+res[1]);
    }

}
