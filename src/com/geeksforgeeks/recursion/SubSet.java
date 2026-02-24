package com.geeksforgeeks.recursion;

import java.util.ArrayList;
import java.util.List;

public class SubSet {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        helper(0,nums,curr, ans);
        return ans;
    }
    void helper(int index, int []nums, List<Integer> curr, List<List<Integer>> ans){

        if(index==nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }
        //include
        List<Integer> include = new ArrayList<>(curr);
        include.add(nums[index]);
        helper(index+1, nums, include,ans);

        //exclude
        helper(index+1, nums, curr, ans);
    }

    public static void main(String arg[]){
        int [] nums={1,2,3};
        for( List<Integer> list: new SubSet().subsets(nums)){
            for(int ele: list){
                System.out.println(ele);
            }
        }
    }
}
