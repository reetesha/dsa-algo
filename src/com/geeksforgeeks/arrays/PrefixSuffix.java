package com.geeksforgeeks.arrays;

public class PrefixSuffix {
    public int pivotIndex(int[] arr) {
        int n= arr.length;
        if(n==1) {
            return 0;
        }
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

            if(i <n-1 && prefixSum[i-1]==sufixSum[i+1]){
                return i;
            };

        }
        return -1;
    }
    public static void main(String arg[]){
        //int [] nums = {1,7,3,6,5,6};
        //int [] nums = {1,2,3};
        int [] nums = {1,2};
        System.out.println(new PrefixSuffix().pivotIndex(nums));

    }
}
