package com.leetcode;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

public class Hashing {
    public boolean uniqueOccurrences(int[] arr) {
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
        boolean result=true;
        HashSet<Integer> set = new HashSet();
        for(Integer key:map.keySet()){
            if(set.contains(map.get(key))){
                return false;
            }else{
               set.add(map.get(key));
            }

        }
        return result;
    }

    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])) {
                int count = map.get(nums[i])+1;
                map.put(nums[i], count);
            }
            else{
                map.put(nums[i], 1);
            }
        }
        Integer [] arr=new Integer[map.size()];
        int i=0;
        for(Integer key:map.keySet()){
            arr[i++] = map.get(key);
        }
        Arrays.sort(arr, Collections.reverseOrder());
        int maxValue= arr[0];
        int maxValueTotal= arr[0];
        for(int j=1;j<arr.length;j++){
            if(maxValue==arr[j]){
                maxValueTotal+=arr[j];
            }
        }

        return maxValueTotal;
    }
    public static void main(String arg[]){
        //int []arr = {1,2,2,1,1,3};
        //int []arr = {1,2};
        //int []arr = {-3,0,1,-3,1,1,1,-3,10,0};
        int []arr = {1,2,2,3,1,4};
        //int []arr = {1,2,3,4,5};
        System.out.println(new Hashing().maxFrequencyElements(arr));
    }
}
