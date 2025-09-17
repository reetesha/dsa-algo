package com.prep;

public class BinarySearch {

    public static void main(String arg[]){
        int arr[]={1,3,5,7,9};
        int target=5;
       System.out.println(new BinarySearch().binarySearch(arr,target));

    }

    int binarySearch(int[] arr, int target) {
        int left=0,right=arr.length-1,mid=left+(right-left)/2;

        while(left<=right){

            if(arr[mid]==target) {
                return mid;
            }
            else if(arr[mid]>target) {
                right=mid-1;
            }
            else {
                left=mid+1;
            }
            mid=left+(right-left)/2;

        }
        return -1;
    }
}
