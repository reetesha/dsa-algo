package com.leetcode.hard;

public class MedianOf2SortedArrays {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        double res=0;
        int n1=nums1.length, n2= nums2.length;
        int [] merg  = new int[n1+n2];
        int maxLength;
        if(n1>n2){
            maxLength= n1;
        }else{
            maxLength= n2;
        }


        return  res;

    }
    public static void main(String arg[]){
        int [] nums1={1,3}, nums2= {2};
        System.out.println(new MedianOf2SortedArrays().findMedianSortedArrays(nums1, nums2));
    }
}
