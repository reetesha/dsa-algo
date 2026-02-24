package com.leetcode.easy;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

public class ArraysAlgo {

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int [] result = new int[nums2.length];

        int [] ret = new int[nums1.length];
        Stack<Integer> stk = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=nums2.length-1;i>=0;i--){
            while(stk.size()>0 && stk.peek()<=nums2[i]){
                stk.pop();
            }
            if(stk.size()==0){
                map.put(nums2[i],-1);
            }else{
                map.put(nums2[i], stk.peek());
            }
            stk.push(nums2[i]);
        }

        for(int j=0;j<nums1.length;j++){
            ret[j] = map.get(nums1[j]);
        }
        return ret;
    }

    public static void main(String arg[]){
        //int []nums1 = {4,1,2}, nums2 = {1,3,4,2};
        int [] nums1 = {2,4}, nums2 = {1,2,3,4};
        ArraysAlgo obj= new ArraysAlgo();

        int[] res=obj.nextGreaterElement(nums1,nums2);
        for(Integer ret:res){
            System.out.println(ret);
        }

    }

}
