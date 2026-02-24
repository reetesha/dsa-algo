package com.gourav;

import java.sql.Array;

public class ArrayAlgo1 {

    public int subArray(int[] arr, int k){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int curMax=0;
            int count=0;
            while( (count+i)<arr.length && count<k){
                curMax+=arr[i+count];
                count++;
            }
            max=Math.max(max,curMax);
        }

        return max;
    }

    public int subArrayOptimized(int[] arr, int k){
        int max=arr[0];

        for(int i=0;i<arr.length;i++){
            max=max-arr[i-k]+arr[i];
        }

        return max;
    }
    public static void main(String arg[]){
        int arr[]={-9,2,4,-7,3,1,6,-5};
        int k=3;
        System.out.println(new ArrayAlgo1().subArray(arr,k) );
    }
}
