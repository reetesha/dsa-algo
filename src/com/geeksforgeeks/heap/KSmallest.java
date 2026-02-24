package com.geeksforgeeks.heap;

import java.util.*;

public class KSmallest {
    public int kthSmallest(int[] arr, int k) {
        // Code here
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<arr.length;i++){
            heap.add(arr[i]);
            if(heap.size()>k){
                heap.remove();
            }
        }
        // Print the k-th smallest element

        return heap.peek();
    }


    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        // Code here

    /*    List<Integer> result = new ArrayList<>();
        for(int num:arr){
            result.add(Math.abs(x-num));
        }*/
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {
            int distA = Math.abs(a - x);
            int distB = Math.abs(b - x);

            // Primary sorting criteria: Sort by distance.
            if (distA != distB) {
                // For a max-heap logic: sort B before A if B is farther away
                return Integer.compare(distB, distA);
            } else {
                // Secondary sorting criteria (tie-breaker): If distances are equal, sort by numerical value (descending for max-heap logic)
                return Integer.compare(b, a);
            }
        });

        for(int i=0;i<arr.length;i++){
            pq.add(arr[i]);
            if(pq.size()>k){
                pq.remove();
            }
        }
        List<Integer> ans = new ArrayList<>();
        while(!pq.isEmpty()){
            ans.add(pq.poll());
        }

        Collections.sort(ans);
        // The problem requires the output list to be sorted in ascending order.
        return ans;

    }

    public int[] topKFrequent(int[] nums, int k) {

        int res[]=new int[k];
        HashMap<Integer, Integer> count= new HashMap<>();
        for(int i=0;i<nums.length;i++) {
            if (count.containsKey(nums[i])) {
                count.put(nums[i], count.get(nums[i]) + 1);
            } else {
                count.put(nums[i], 1);
            }
        }
            //PriorityQueue<Integer> pq= new PriorityQueue<>((a, b) -> count.get(a) - count.get(b));
        PriorityQueue<Integer> pq= new PriorityQueue<>();


        for(Map.Entry<Integer, Integer> entry:count.entrySet()){
            pq.add(entry.getKey());
            if(pq.size()>k){
                pq.remove();
            }
        }
            int i=0;
            while(!pq.isEmpty()){
             res[i++] = pq.poll();
            }
        return res;
    }
    public static void main(String arg[]){
        int arr[] = {1,2,3,4,5}, k = 4, x = 3;
        //
        for(int res:new KSmallest().findClosestElements(arr, k, x)) {
        System.out.println(res);
        }
        //int nums[] = {1,1,1,2,2,3}, k = 2;
        //int nums[] = {4,1,-1,2,-1,2,3}, k = 2;
        //for(int res:new KSmallest().topKFrequent(nums, k)) {
        //System.out.println(res);
        //}
    }
}
