package com.prep;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class BubbleSort {

    public static void main(String arg[]) {
        int nums[] = {3,5,4,8,6};
        BubbleSort bubbleSort = new BubbleSort();

        int[] result = bubbleSort.bubbleSort(nums);

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }

    }

    int[] bubbleSort(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = 0; j < nums.length - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
        return nums;
    }

}

