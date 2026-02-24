package com.geeksforgeeks.recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StringRecursion {
   /* public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> path=new ArrayList<>();
        subSeqRec(0, nums.length , nums, path, ans);
        return ans;
    }

    void subSeqRec(int i, int n, int [] nums, List<Integer> path,  List<List<Integer>> ans){
        if(i==n){
            ans.add(new ArrayList<>(path));
            return ;
        }
        subSeqRec(i+1,n, nums, path, ans);
        List<Integer> subsetWithCurrent = new ArrayList<>(path);
        subsetWithCurrent.add(nums[i]);
        subSeqRec(i+1,n, nums, subsetWithCurrent, ans);
    }*/
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> path=new ArrayList<>();
        // Sort the array to group duplicates together.
        Arrays.sort(nums);
        subsetsWithDupRec(0, nums.length , nums, path, ans);
        return ans;
    }
    void subsetsWithDupRec(int i, int n, int [] nums, List<Integer> path,  List<List<Integer>> ans){
        if(i==n){
            ans.add(new ArrayList<>(path));
            return ;
        }

        int nextUniqueIndex = i + 1;
        while (nextUniqueIndex < nums.length && nums[nextUniqueIndex] == nums[i]) {
            nextUniqueIndex++;
        }
        subsetsWithDupRec(nextUniqueIndex,n, nums, path, ans);
        List<Integer> subsetWithCurrent = new ArrayList<>(path);
        subsetWithCurrent.add(nums[i]);
        subsetsWithDupRec(i+1,n, nums, subsetWithCurrent, ans);
    }
    public static void main(String arg[]){
        //String s = "daabcbaabcbc", part = "abc";
        //System.out.println(new StringRecursion().removeOccurrences(s, part));
        /*int [] nums= {1,2,3};
        List<List<Integer>> res =new StringRecursion().subsets(nums);
        System.out.println("Input: nums = {1, 2, 3}");
        System.out.println("Output: " + res);*/

        int [] nums= {4,4,4,1,4};
        List<List<Integer>> subsets = new StringRecursion().subsetsWithDup(nums);
        System.out.println("Input: nums = {4,4,4,1,4}");
        System.out.println("Output: " + subsets);

    }
}
