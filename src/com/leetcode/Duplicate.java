package com.leetcode;

import java.util.HashSet;

public class Duplicate {
    public boolean containsDuplicate(int[] nums) {
    HashSet<Integer> set = new HashSet<>();
    if(nums.length==0) return false;
    if(nums.length==1) return false;
    if(nums.length>1) set.add(nums[0]);
    for(int i=1;i<nums.length;i++){
        if(set.contains(nums[i])) return true;
        set.add(nums[i]);
    }
    return false;
    }
    public static void main(StringAlgo[] args) {
        Duplicate duplicate = new Duplicate();
        System.out.println(duplicate.containsDuplicate(new int[]{1,1,1,3,3,4,3,2,4,2}));
    }
}
