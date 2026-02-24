package com.geeksforgeeks.arrays;

import java.util.ArrayList;
import java.util.List;

public class SubArray {

    public List<List<Integer>> getSubArrays(int[] arr) {
        // code here
        List<List<Integer>> result = new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                List<Integer> res= new ArrayList<Integer>();
                for (int k = i; k <= j; k++) {
                    res.add(arr[k]);
                }
                result.add(res);
            }
        }
        return result;
    }

    public static int findEquilibrium(int arr[]) {
        // code here
        int n= arr.length;
        int prefixSum[]=new int[n], sufixSum[]= new int[n];
        prefixSum[0]=arr[0];
        sufixSum[n-1] = arr[n-1];

        for(int i=1;i<n;i++){
            prefixSum[i]=prefixSum[i-1]+ arr[i];
        }

        for(int i=n-2;i>=0;i--){
            sufixSum[i]=sufixSum[i+1]+ arr[i];
        }
        if(n==2){
            if(sufixSum[0]==0){
                return 0;
            };
        }

        for(int i=0;i<n;i++){
           if(i==0){
             if(sufixSum[i+1]==0){
                return i;
            }
             continue;
           }
            if(i==n-1){
                if(prefixSum[i-1]==0){
                    return i;
                }
            }

            if(prefixSum[i-1]==sufixSum[i+1]){
                return i;
            };

        }
        return -1;

    }

    public int[] productExceptSelf(int[] nums) {
        int n= nums.length;

        int [] prefixSum=new int[n];prefixSum[0] = nums[0];
        int [] sufixSum=new int[n];sufixSum[n-1] = nums[n-1];

        int [] res=new int[n];

        for(int i=1;i<n;i++){
            prefixSum[i]=prefixSum[i-1]* nums[i];
        }

        for(int j=n-2;j>=0;j--){
            sufixSum[j]=sufixSum[j+1]* nums[j];
        }

        for(int k=0;k<n;k++){
            res[k]=prefixSum[k]*sufixSum[k];
        }

        return res;
    }
    public static void main(String arg[]){
        //int arr[] = {1, 2, 0, 3};
        //int arr[] = {-7, 1, 5, 2, -4, 3, 0};
        //int arr[] = {1, 2, 3, 4};
        //int arr[] = {1,7,7};;
        //int arr[] = {1,7,3,6,5,6};
        int arr[] = {1,2,3};
        //int arr[] = {2, 1,-1};
        //int arr[] = {1,-1,2};
        //int arr[] = {0,0};
        //int arr[] = {-1,-1,-1,-1,-1,1};
        //new SubArray().getSubArrays(arr);
        System.out.println(new SubArray().findEquilibrium(arr));
        //System.out.println(new SubArray().productExceptSelf(arr));
    }
}
