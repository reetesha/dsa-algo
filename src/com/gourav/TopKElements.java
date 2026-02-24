package com.gourav;

import java.util.*;

public class TopKElements {
    public static int[] getTopK(int[] nums, int k) {
        // PriorityQueue is a Min-Heap by default in Java
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);
            // If heap size exceeds k, remove the smallest element
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // Convert the heap into an array
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = minHeap.poll();
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums = {3, 1, 4, 4, 5, 2, 6, 1};
        int k = 3;
        System.out.println(Arrays.toString(getTopK(nums, k)));
        // Output: [4, 5, 6] (Order may vary)
    }
}
