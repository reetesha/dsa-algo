package com.leetcode;

public class BinarySearch {
    public int search(int[] nums, int target) {
        int left=0,right=nums.length-1;
        while(left<=right){
            int mid=(left+right)/2;
            if(nums[mid]==target) return mid;
            else if(target>nums[mid]) {
                left=mid+1;
            }
            else {
                right=mid-1;
            }
        }

        return -1;
    }

    public static void main(StringAlgo[] args) {
        //int nums[] = {-1,0,3,5,9,12}, target = 9;
        int nums[] = {-1,0,3,5,9,12}, target = 0;
        System.out.println(new BinarySearch().search(nums, target));
    }
}
