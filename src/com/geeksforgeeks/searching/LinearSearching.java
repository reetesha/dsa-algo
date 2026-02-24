package com.geeksforgeeks.searching;

public class LinearSearching {

    boolean linearSearch(int [] arr, int key){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                return true;
            }
        }
        return false;
    }
    boolean binarySearch(int [] arr, int key){
        int l=0, r=arr.length;
        int mid;
        while(l<=r){
            mid=l+(r-l)/2;
            if(arr[mid]==key){
                return true;
            }else if(arr[mid]>key){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return false;
    }
//Todo: 24Oct25
    int aalinearSearchRec(int [] arr, int key){

        if(arr[0]==key){
            return 1;
        }

        return -1;
    }
    //Todo: 24Oct25
    int aabinarySearchRec(int [] arr, int key){

        if(arr[0]==key){
            return 1;
        }

        return -1;
    }

/*    public int pivotIndex(int[] nums) {
        int l=0, r=nums.length;

        while(l<=r){
            int mid=l+(r-l)/2;
            if(nums[mid]>nums[mid-1])
                return mid;
        }

    }*/
    public static void main(String arg[]){
        //int [] arr= {1,2,3,4,5,6,7,8,9}; int key=0;
        //int [] nums = {1,7,3,6,5,6};
        int []nums = {3,4,5,1,2};
        //System.out.println(new Searching().linearSearch(arr, key));
        //System.out.println(new Searching().binarySearch(arr, key));
        //System.out.println(new Searching().pivotIndex(nums));
    }
}
