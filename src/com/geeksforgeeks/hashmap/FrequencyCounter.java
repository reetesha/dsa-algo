package com.geeksforgeeks.hashmap;

import java.util.*;

public class FrequencyCounter {
    void freqCount(int [] arr){
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i], map.get(arr[i])+1);
            }else{
                map.put(arr[i], 1);
            }
        }

        for(Map.Entry<Integer, Integer> enty:map.entrySet()){
            System.out.println("Key="+enty.getKey()+", count="+enty.getValue());

        }
    }

    public boolean isSubset(int a[], int b[]) {
        // Your code here
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<a.length;i++){
            if(map.containsKey(a[i])){
                map.put(a[i], map.get(a[i])+1);
            }else{
                map.put(a[i], 1);
            }
        }
        int count=0;
        for(int j=0;j<b.length;j++){
            if(map.containsKey(b[j]) && map.get(b[j])>0 ){
                count++;
                map.put(b[j], map.get(b[j])-1);
            }
        }
        if(count==b.length){
            return true;
        }else{
            return false;
        }

    }
    String firstRepChar(String s) {
        // code here
        Set<Character> map = new HashSet<>();

        for(int i=0;i<s.length();i++){
            if(map.contains(s.charAt(i))){
                return String.valueOf(s.charAt(i));
            }else{
                map.add(s.charAt(i));
            }
        }

        return "-1";
    }

    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet();
        int ans=0;
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }

        for(int num:set){
            if(!set.contains(num-1)){
                int curr=0;
                while(set.contains(num+curr)){
                    curr++;
                }
                ans= Math.max(ans, curr);
            }

        }

        return ans;
    }

/*    public List<List<String>> groupAnagrams(String[] strs) {

    }*/
    public static void main(String arg[]){
        int arr[]= {1,2,2,2,4,5,5};
        //int a[]= {11,7,1,13,21,3,7,3};
        //int b[]= {11,3,7,1,7};
        int a[]= {1,2,2};
        int b[]= {1,1};
        //Group Anagram
        String strs[] = {"eat","tea","tan","ate","nat","bat"};



        //new FrequencyCounter().freqCount(arr);
        //System.out.println(new FrequencyCounter().isSubset(a,b));
        String s = "geeksforgeeks";
        //System.out.println(new FrequencyCounter().firstRepChar(s));longestConsecutive
        int []nums = {100,4,200,1,3,2};
        System.out.println(new FrequencyCounter().longestConsecutive(nums));
    }
}
