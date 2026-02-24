package com.geeksforgeeks.searching;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BinarySearch {
    //1. Todo: 24Oct25
    int linearSearchRecursionWithIndex(int i, int [] arr, int key){

        if(i==arr.length){
            return 0;
        }

        if(key==arr[i]){
            return i;
        }
        return linearSearchRecursionWithIndex(i+1,arr,key);
    }

    /**
     * Finds the index of a target value in an array using recursion without an index parameter.
     *
     * @param arr The array to search in.
     * @param target The value to search for.
     * @return The index of the target if found, otherwise -1.
     */
    public static int linearSearchRecursiveWithoutIndex(int[] arr, int target) {
        // Base Case 1: If the array is empty, the target is not found.
        if (arr.length == 0) {
            return -1;
        }

        // Base Case 2: If the first element is the target, return 0 (its index in the current subarray).
        if (arr[0] == target) {
            return 0;
        }

        // Recursive Step: Search the rest of the array (from the second element onward).
        // A new, smaller array is created for each recursive call.
        int[] subArray = Arrays.copyOfRange(arr, 1, arr.length);
        int result = linearSearchRecursiveWithoutIndex(subArray, target);

        // If the element was found in the subarray, adjust the index for the original array.
        if (result != -1) {
            return result + 1;
        }

        // Otherwise, the element was not found.
        return -1;
    }

    int binarySearch(int [] arr, int key, int l, int r){
        int mid;
        while(l<=r){
            mid=l+(r-l)/2;
            if(arr[mid]==key){
                return mid;
            }else if(arr[mid]>key){
                r=mid-1;
            }else{
                l=mid+1;
            }
        }
        return -1;
    }

    boolean binarySearchRecursion(int [] arr, int key, int l, int r){
        if(l>r){
            return false;
        }
        int mid= l+ (r-l)/2;

        if(arr[mid]==key){
            return true;
        }
        if(arr[mid]>key){
            return binarySearchRecursion(arr, key,l,mid-1);
        } else{
            return binarySearchRecursion(arr, key,mid+1,r);
        }
    }

    //Todo: Find PivotIndex
    /*    public int pivotIndex(int[] nums) {
            int l=0, r=nums.length;

            while(l<=r){
                int mid=l+(r-l)/2;
                if(nums[mid]>nums[mid-1])
                    return mid;
            }

        }*/

    //Todo: Search in Pivot Index:

    // Function to return pivot (index of the smallest element)
     int findPivot(int[] arr, int lo, int hi) {
         while (lo <=hi) {

             // The current subarray is already sorted,
             // the minimum is at the low index
             if(arr[lo]<=arr[hi]){
                 return lo;
             }

             int mid=(lo+hi)/2;
             // The right half is not sorted. So
             // the minimum element must be in the
             // right half
             if(arr[mid]>arr[hi]){
                 lo=mid+1;
             }
             // The right half is sorted. Note that in
             // this case, we do not change high to mid - 1
             // but keep it to mid. The mid element
             // itself can be the smallest
             else {
                 hi=mid;
             }

         }
         return lo;
    }
    //153. Find Minimum in Rotated Sorted Array

    public int findMin(int[] nums) {

        return nums[findPivot(nums, 0, nums.length-1)];
    }

    //33. Search in Rotated Sorted Array

   public int searchBS2Pass(int[] nums, int target) {
         int lo=0,hi=nums.length;

        int pivot = findPivot(nums, 0, nums.length-1);

         if(nums[pivot]==target){
             return pivot;
         }

         if(pivot==0){
             return binarySearch(nums, target, 0,nums.length-1 );
         }
         if(target>=nums[0]){
             return binarySearch(nums, target, 0,pivot-1);
         }
         return binarySearch(nums, target, pivot+1,nums.length-1 );
    }

    /**
     * Searches for a target element in a rotated sorted array using
     * binary search with modulo arithmetic after finding the pivot.
     *
     * @param nums The rotated sorted array.
     * @param target The element to search for.
     * @return The index of the target, or -1 if not found.
     */
    public int searchUsingModule(int[] nums, int target) {
        int n = nums.length;
        if (n == 0) {
            return -1;
        }

        // Step 1: Find the pivot index (index of the minimum element)
        int pivot = findPivot(nums, 0, n - 1);

        // Step 2: Perform binary search on the "unrotated" array using modulo
        int low = 0;
        int high = n - 1;

        while (low <= high) {
            // Calculate mid index as in standard binary search
            int mid = low + (high - low) / 2;

            // Map the mid index back to the original (rotated) array using the pivot
            int realMid = (mid + pivot) % n;

            if (nums[realMid] == target) {
                return realMid;
            } else if (nums[realMid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    public int search(int[] nums, int target) {
        // Initialize two pointers, lo and hi, at the start
        // and end of the array
        int lo=0, hi=nums.length-1;

        while(lo<=hi){
            int mid=lo+(hi-lo)/2;

            // If key found, return the index
            if(nums[mid]==target){
                return mid;
            }

            //If left array is sorted
            if(nums[mid]>=nums[lo]){

                // If the key lies within this sorted half,
                // move the hi pointer to mid - 1
                if(target>=nums[lo] && target<nums[mid]){
                    hi=mid-1;
                }
                // Otherwise, move the lo pointer to mid + 1
                else{
                    lo=mid+1;
                }
            }
            //If right array is sorted
            else{
                // If the key lies within this sorted half,
                // move the lo pointer to mid + 1
                if(target>nums[mid] && target<=nums[hi]){
                    lo=mid+1;
                }
                // Otherwise, move the hi pointer to mid - 1
                else{
                    hi=mid-1;
                }
            }
        }
        // Key not found
        return -1;
    }
    // Sorted array
    // Find number of sorted array etc

    //Todo:Ceil & Floot

    ////Todo:  Koko Eating banana: Floor

    /// Todo: Find Median in Sorted array: Partition
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        return 0;
    }


    public int missingNumber(int[] nums) {
        int n=nums.length;
        int correct=0;
        int i=0;
        while(i<n){
            correct= nums[i];
            if(nums[i] < n && nums[i]!=nums[correct] ){
                int temp = nums[correct];
                nums[correct]= nums[i];
                nums[i]= temp;
            }else{
                i++;
            }
        }
        //List<Integer> ans = new ArrayList<>();
        for(int j=0;j<nums.length;j++){
            if(nums[j]!=j){
                return j;
            }
        }
    return 0;
    }
    public int findDuplicate(int[] nums) {
        int n=nums.length;
        int correct=0;
        int i=0;
        while(i<nums.length){
            correct= nums[i]-1;
            if(nums[i]!=nums[correct] ){
                int temp = nums[correct];
                nums[correct]= nums[i];
                nums[i]= temp;
            }else{
                i++;
            }
        }
        for(int j=0;j<nums.length;j++){
            if(nums[j]!=j+1){
                return nums[j];
            }
        }
        return 0;
    }

    public List<Integer> findDuplicates(int[] nums) {
        int n=nums.length;
        int correct=0;
        int i=0;
        while(i<nums.length){
            correct= nums[i]-1;
            if(nums[i]!=nums[correct] ){
                int temp = nums[correct];
                nums[correct]= nums[i];
                nums[i]= temp;
            }else{
                i++;
            }
        }
        List<Integer> ans = new ArrayList<>();
        for(int j=0;j<nums.length;j++){
            if(nums[j]!=j+1){
                ans.add(nums[j]);
            }
        }
        return ans;
    }
    public static void main(String arg[]){
        //int [] nums = {3,0,1};
        int[] arr = {5, 6, 7, 8, 9, 10, 1, 2, 3};
        int key = 3;
        //System.out.println(new BinarySearch().findPivot(arr,0,arr.length-1));
        //int [] nums = {4,3,2,7,8,2,3,1};
        //System.out.println(new BinarySearch().missingNumber(nums));

        //int [] nums={3,4,5,1,2};
        //int [] nums={4,5,6,7,0,1,2};
        /*int [] nums= {4,5,6,7,0,1,2};
        int target = 0;*/
        int [] nums= {5,1,3};
        //int [] nums= {3,1};
        int target = 3;
        //System.out.println(new BinarySearch().findMin(nums));
        //System.out.println(new BinarySearch().searchSingle(nums, target));
        //System.out.println(new BinarySearch().findDuplicates(nums));
        //int [] arr= {1,2,3,4,5,6,7,8,9}; int key=6;
        //int [] nums = {1,7,3,6,5,6};
        //int []nums = {3,4,5,1,2};
        //System.out.println(new BinarySearch().linearSearch(arr, key));
        //System.out.println(new BinarySearch().binarySearch(arr, key));

        //Linear Search Recursion:
        //System.out.println(new BinarySearch().linearSearchRecursionWithIndex(arr, key));
        //System.out.println(new BinarySearch().linearSearchRecursiveWithoutIndex( arr, key));

        //Binary Search Recursion:
        //System.out.println(new Searching().binarySearch(arr, key));
        //System.out.println(new BinarySearch().binarySearchRecursion( arr, key,0, arr.length));

        //System.out.println(new Searching().pivotIndex(nums));
    }
}
