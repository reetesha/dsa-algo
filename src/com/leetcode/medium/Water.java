package com.leetcode.medium;

public class Water {

    public int maxArea(int[] height) {
        int left=0,right=height.length-1,maxArea=0;

        while(left<right){
            int area=0;
            area=Math.min(height[left], height[right])* (right-left);
            maxArea = Math.max(maxArea, area);

            if(height[left]<height[right]) {
                left++;
            }
            else{
                right--;
            }
        }
        return maxArea;
    }
    public int trap(int[] height) {

        int left=0, right=height.length-1;
        int leftMax=height[left], rightMax=height[right];
        int totalWater=0;

        while(left<right){
            if(leftMax<rightMax){
                left++;
                leftMax = Math.max(leftMax,height[left]);
                totalWater+= leftMax - height[left];
            }
            else {
                right--;
                rightMax = Math.max(rightMax,height[right]);
                totalWater+= rightMax - height[right];
            }
        }
        return totalWater;

    }

    public static void main(String arg[]){
        int height[] = {0,1,0,2,1,0,1,3,2,1,2,1};
        //int height[] = {1,8,6,2,5,4,8,3,7};
        //int height[] = {1,8,6,2,5,4,8,3,7};
        //int height[] = {4,2,0,3,2,5};

        System.out.println(new Water().trap(height));

    }
}
