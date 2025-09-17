package com.prep;

public class SelectionSort {

    public static void main(String arg[]) {
        int nums[] = {3,5,4,8,6};
        SelectionSort selectionSort = new SelectionSort();

        int[] result = selectionSort.selectionSort(nums);

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }

    }

    int[] selectionSort(int[] nums) {
        for (int i = 0; i < nums.length ; i++) {
            int minIndex = i;
            for (int j = i+1; j < nums.length; j++) {
                if (nums[i] > nums[j]) {
                    minIndex = j;
                }
            }
            if(i!=minIndex) {
                int temp = nums[i];
                nums[i] = nums[minIndex];
                nums[minIndex] = temp;
            }
        }
        return nums;
    }
}

