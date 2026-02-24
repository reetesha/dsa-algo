package com.geeksforgeeks.recursion;

public class NormalRecursion {

    int headRecursion(int []arr, int ans, int n){
        if(n<=0){
            return 0;
        }
        ans=arr[n-1]+headRecursion(arr, ans, n-1);
        return ans;

    }

    public int largest(int[] arr) {
        // code here

        return helper(arr, 0);
    }

    int helper(int[] arr, int i){

        if(i==arr.length-1){
            return arr[i];
        }
        int ans = helper(arr, i+1);
        return Math.max(ans, arr[i]);

    }


/*
    int arraySum(int arr[]) {
        // code here
        if(arr.length<=0){
            return 0;
        }
        int ans=0;
        return helper(arr,arr.length-1, ans);

    }
    int helper(int arr[], int n, int ans){
        if(n<=0){
            return 0;
        }
        ans=arr[n-1]+helper(arr, n-1, ans);
        return ans;

    }
*/
    public static void main(String arg[]){
        int arr[]= {5,4,3,2,1};
        int ans=0;
        new NormalRecursion().largest(arr);
    }
}
