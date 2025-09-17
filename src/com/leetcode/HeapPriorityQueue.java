package com.leetcode;

import java.util.Comparator;
import java.util.PriorityQueue;

public class HeapPriorityQueue {
    public static void main(StringAlgo[] args) {
        /*int[] nums={4,5,8,2};
        KthLargest kthLargest = new KthLargest(3,nums);

        System.out.println(kthLargest.add(3));
        System.out.println(kthLargest.add(5));
        System.out.println(kthLargest.add(10));
        System.out.println(kthLargest.add(9));
        System.out.println(kthLargest.add(4));*/

        //int[] nums={2,7,4,1,8,1};
        int[] nums={1};
        System.out.println(new HeapPriorityQueue().lastStoneWeight(nums));
    }

    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int stone : stones) {
            heap.add(stone);
        }
        while (heap.size() > 1) {
            int stone1 = heap.remove();
            int stone2 = heap.remove();
            if (stone1 != stone2) {
                heap.add(stone1-stone2);
            }
        }
    return heap.isEmpty() ? 0 : heap.remove();
    }
}

class KthLargest {
    int k;
    PriorityQueue<Integer> minHeap;
    public KthLargest(int k, int[] nums) {
        this.k = k;
        minHeap = new PriorityQueue<Integer>();
        for (int num : nums) {
            add(num);
        }
    }

    public int add(int val) {
        if(minHeap.size()<k || val> minHeap.peek() ){
            minHeap.add(val);
            if(minHeap.size()>k){
                minHeap.remove();
            }
        }
        return minHeap.peek();
    }
}

