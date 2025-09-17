package com.prep;

public class BinarySort {

    public static void main(String arg[]) {
        int nums[] = {3,5,4,8,6};
        BinarySort bubbleSort = new BinarySort();

        int[] result = bubbleSort.BinarySort(nums);

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }

    }
    int[] BinarySort(int[] nums) {
        int mid = nums.length / 2;
        for (int i = 0; i < nums.length /2; i++) {
        }
        return nums;
    }

}

