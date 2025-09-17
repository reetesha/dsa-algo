package com.leetcode;

public class JumpGame {
    public boolean canJump(int[] nums) {
        int jump=0;
        while(jump<nums.length-1){
            while(nums[jump]>1){
                jump+=nums[jump];
            }
            if(jump==nums.length-1) return true;
            jump++;
        }
        return false;
    }
    public static void main(StringAlgo arg[]){
        int[] nums = {2,3,1,1,4};
        //int[] nums = {2,0,0};
        System.out.println(new JumpGame().canJump(nums));
    }

}
