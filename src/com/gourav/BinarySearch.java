package com.gourav;

import com.leetcode.medium.BinarySrch;

public class BinarySearch {

    public int findCeil(int[] nums, int target) {
        // code here
        int l=0,r=nums.length-1;
        int ans = -1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(target>nums[mid]){
                l=mid+1;
            }else{
                ans = mid;
                r=mid-1;
            }
        }
        return ans;
    }
    public static void main(String arg[]){
        int nums[] = { 1, 2, 8, 10, 11, 12, 19};
        int target = 7;
        System.out.println(new BinarySearch().findCeil(nums, target));


    }
}
