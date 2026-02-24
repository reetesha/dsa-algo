package com.geeksforgeeks.arrays;

public class StringDS {
    public void reverseString(char[] s) {
        int l=0, r=s.length-1;
        while(l<r){
            char temp = s[l];
            s[l]=s[r];
            s[r]= temp;
            l++;r--;
        }
    }
    //Juggling algo
    /*public void rotate(int[] nums, int k) {
        int i=0;
        while(k<nums.length){
            int temp = nums[i];
            nums[i] = nums[k];
            nums[k]=temp;
            i++;k++;
        }
    }*/

    public void revers(int nums[], int l, int r){
        while(l<r){
            int temp = nums[l];
            nums[l]=nums[r];
            nums[r]= temp;
            l++;r--;
        }
    }
    //Juggling algo
    public void rotate(int[] nums, int k) {
        revers(nums, 0, nums.length-1);

        revers(nums, 0, k-1);
        revers(nums, k, nums.length-1);

        int i=0;
        while(k<nums.length){
            int temp = nums[i];
            nums[i] = nums[k];
            nums[k]=temp;
            i++;k++;
        }
    }

    public int removeElement(int[] nums, int val) {
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }

    public int[] twoSum(int[] numbers, int target) {
        int l=0, r=numbers.length-1;
        int res[]= new int[2];

        while(l<r){
            int sum = numbers[l]+numbers[r];
            if(sum==target){
                res[0]= l+1;
                res[1]=r+1;
                return res;
            }
            else if(sum<target){
                l+=1;
            }else{
                r-=1;
            }
        }
        return res;
    }

    public int maxArea(int[] height) {
        int n= height.length-1, maxArea=0;
        int l=0, r=n;
        int length=Math.min(height[l], height[r]);
        int breadth=r-l;
        maxArea = length*breadth;

        while(l<r){
            length = Math.min(height[l], height[r]);
            maxArea = Math.max(maxArea, length*breadth);
            if(height[l]<height[r]){
                l++;
            }else{
                r--;
            }
            breadth--;
        }
        return maxArea;
    }

    public static void main(String arg[]){
        //int []nums = {2,7,11,15}; int target = 9;

        //int []height = {1,8,6,2,5,4,8,3,7};
        int []height = {2,1};
        System.out.println(new StringDS().maxArea(height));
        //new StringDS().twoSum(nums, target);
        //System.out.println(new StringDS().removeElement(nums, val));twoSum
        //int nums[] = {1,2,3,4,5,6,7};int k = 3;
        //new StringDS().rotate(nums, k);
        //char[] s = {'h','e','l','l','o'};
        //new StringDS().reverseString(s);
        //System.out.println(s);
    }

}
