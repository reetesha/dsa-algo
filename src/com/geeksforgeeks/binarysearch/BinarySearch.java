package com.geeksforgeeks.binarysearch;

import com.leetcode.medium.BinarySrch;

public class BinarySearch {

    boolean binarySearch(int []nums, int target){
        int n= nums.length;
        int l=0,r=n-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(nums[mid]==target){
                return true;
            }else if(nums[mid]>target){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return false;
    }

    int binarySearchRec(int l, int r, int []nums, int target){
        if(l>r){
            return -1;
        }
        int mid=l+(r-l)/2;

        if(nums[mid]==target){
            return mid;
        } else if(nums[mid]<target){
            return binarySearchRec(mid+1, r, nums, target);
        }else{
            return binarySearchRec(l, mid-1, nums, target);
        }
    }
/*    int binarySearchRec(int l, int r, int []nums, int target){
        if(l>r){
            return -1;
        }
        int mid=l+(r-l)/2;

        if(nums[mid]==target){
            return mid;
        } else if(nums[mid]<target){
            return binarySearchRec(mid+1, r, nums, target);
        }else{
            return binarySearchRec(l, mid-1, nums, target);
        }
    }*/
    public static void main(String arg[]){
        int nums[] ={2,3,4,7,9};int target=9;
        System.out.println(new BinarySearch().binarySearch(nums, target));

    }
}
