package com.geeksforgeeks.matrix;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Array2Day {

    public int[] prefixSum(int []arr){
        int result[]=new int[arr.length];
        int prefixSum= arr[0];
        result[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            result[i] = arr[i]+result[i-1];
        }
        return result;
    }
    public int[] sufixSum(int []arr){
        int result[]=new int[arr.length];
        result[arr.length-1]=arr[arr.length-1];
        for(int i=arr.length-2;i>=0;i--){
            result[i] = arr[i]+result[i+1];
        }
        return result;
    }

    // Function to find equilibrium point in the array.
    public static int findEquilibrium(int arr[]) {
        // code here
        int prefix[]= new Array2Day().prefixSum(arr);
        int sufix[]= new Array2Day().sufixSum(arr);
        for(int i=0;i<arr.length;i++){
            if(prefix[i]==sufix[i]){
                return i;
            }
        }
        return -1;
    }

    public int[] prefixProd(int []arr){
        int result[]=new int[arr.length];
        int prefixSum= arr[0];
        result[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            result[i] = arr[i]*result[i-1];
        }
        return result;
    }
    public int[] sufixProd(int []arr){
        int result[]=new int[arr.length];
        result[arr.length-1]=arr[arr.length-1];
        for(int i=arr.length-2;i>=0;i--){
            result[i] = arr[i]*result[i+1];
        }
        return result;
    }
    public int[] productArray(int arr[]) {
        // code here
        int result[]= new int[arr.length];
        int prefix[]= new Array2Day().prefixProd(arr);
        int sufix[]= new Array2Day().sufixProd(arr);
        for(int i=0;i<arr.length;i++){
            result [i]= prefix[i]*sufix[i+1];
        }
        return result;
    }
    int maxSubarraySum(int[] arr) {
        // Code here
        int maxSoFar = arr[0];
        int res = arr[0];
        for(int i=1;i<arr.length;i++){
            maxSoFar = Math.max(maxSoFar+arr[i], arr[i]);
            res = Math.max(maxSoFar, res);
        }
        return res;
    }

    public int majorityElement(int[] nums) {
        int candidate=0,vote=0;
        for(int i=0;i<nums.length;i++){
            if(vote==0){
                candidate = nums[i];
                vote++;
            }
            else if(candidate==nums[i]){
                vote++;
            }else{
                vote--;
            }
        }
        return candidate;
    }

    //Approach 1: Boyer-Moore Voting Algorithm
    public List<Integer> majorityElement2(int[] nums) {
        int n= nums.length;
        List<Integer> res= new ArrayList<>();
        int cand1=-1, cand2=-1, vot1=0,vot2=0;

        for(int i=0;i<nums.length;i++){
            //New candidate 1 of vote count is zero
            if(cand1==nums[i]){
                vot1++;
            }
            //Increase vote count for candidate 2
            else if(cand2==nums[i]){
                vot2++;
            }
            //New candidate 2 of vote count is zero
            else if(vot1==0){
                cand1=nums[i];
                vot1++;
            }
            //Increase vote count for candidate 1
            else if(vot2==0){
                cand2=nums[i];
                vot2++;
            }
            // Decrease counts of neither candidate
            else{
                vot1--;vot2--;
            }
        }

        int count1=0,count2=0;
        for(int j=0;j<nums.length;j++){
            if(nums[j]==cand1){
                count1++;
            }else if(nums[j]==cand2){
                count2++;
            }
        }

        if(count1>n/3){
            res.add(cand1);
        }
        if(count2>n/3){
            res.add(cand2);
        }

        return res;
    }

    String reverseWithSpacesIntact(String S) {
        // your code here
        int i=0;
        int j=S.length()-1;
        while(i<j){
            if(S.charAt(i)== ' '){
                i++;
            }
            else if(S.charAt(j)== ' '){
                j--;
            }
            else{
                Character temp = S.charAt(i);
                S.replace(S.charAt(j), S.charAt(i));
                S.replace(S.charAt(j), temp);
            }
        }
        return S;
    }

    public int[] twoSum(int[] numbers, int target) {
        int i=0,j=numbers.length-1;
        int result[]= new int[2];
        while(i<j){
            if((numbers[i]+numbers[j])==target){
                result[0] = i;
                result[1] = j;
                return result;
            }else if((numbers[i]+numbers[j])>target){
                j--;
            }
            else {
                i++;
            }

        }
        return result;
    }

/*    public int trap(int[] height) {

    }*/
    public void rotate(int[] nums, int k) {
        int n= nums.length;
        k=k%n;
        //revers full
        revers(nums, 0, n-1);

        //revers k
        revers(nums, 0, k-1);

        //revers n-k
        revers(nums, k, n-1);

    }
    public void revers(int[] nums, int start, int end){
        while(start<end){
            int temp= nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;end--;
        }
    }
    public int maxArea(int[] height) {
        int left=0,right=height.length-1;
        int area=0, breadth= height.length-1;
        while(left<right){
            area = Math.max(area, Math.min(height[left],height[right])*breadth );
            if(height[left]<=height[right]){
                left++;
            }else{
                right--;
            }
            breadth--;
        }
        return area;
    }

    char firstRep(String S) {
        // your code here
        char res='#';
        HashMap<Character, Integer> map = new HashMap();
        for(int i=0;i<S.length();i++){
            if(map.containsKey(S.charAt(i))){
                int count = map.get(S.charAt(i))+1;
                map.put(S.charAt(i),count);
            } else{
                map.put(S.charAt(i),1);
            }
        }
        for(int i=0;i<S.length();i++){
            if(map.containsKey(S.charAt(i))){
                return S.charAt(i);
            }

        }
        return  res;

    }
    public static void main(String arg[]){
        String S= "geeksforgeeks";
            // your code here
        System.out.println(new Array2Day().firstRep(S));
        /*int [] arr={3,5,-2,-3,-6,-6};
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])) {
                int count = map.get(arr[i])+1;
                map.put(arr[i], count);
            }
            else{
                map.put(arr[i], 1);
            }
        }
        boolean result=false;
        for(Integer key:map.keySet()){
            if(map.get(key)>1){
                result=true;
            }
        }*/
        ///int [] nums = {1,8,6,2,5,4,8,3,7};
        //System.out.println(new Array2Day().maxArea(nums));
      //int nums[] = {1,2,3,4,5,6,7};int k = 3;
        //int nums[] = {-1,-100,3,99};int k = 2;
        //int nums[] = {1,2,3,4,5,6,7};int k = 3;
        //int [] nums= {3,2,3};
        //int [] nums= {1};
        //int [] nums= {2,1,1,3,1,4,5,6};
        //int [] nums= {2,7,11,15};
        /*int [] nums= {3,3,1,1,1,2,2,2};
        new Array2Day().majorityElement2(nums);*/
        //new Array2Day().twoSum(nums,9);
        //new Array2Day().reverseWithSpacesIntact(nums,9);
        //new Array2Day().rotate(nums, k);


        //int [] arr = {5,4,3,10,2};
    //int [] arr = {3,4,-7,1,-3,-3,6};
    //1, 2, 0, 3
   //int [] arr = {6,5,5};
    //new Array2Day().prefixSum(arr);
    //new Array2Day().sufixSum(arr);
    //System.out.println(new Array2Day().majorityElement(arr));
    }
}
