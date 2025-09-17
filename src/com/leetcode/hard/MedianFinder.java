package com.leetcode.hard;

import java.util.ArrayList;
import java.util.List;

public class MedianFinder {
    List<Integer> list=new ArrayList<>();
    public MedianFinder() {

    }

    public void addNum(int num) {
        list.add(num);
    }

    public double findMedian() {
        double median=Float.MIN_VALUE;
        for(int ele:list){
            median+=ele;
        }
        return median/list.size();
    }
    public static void main(String arg[]){
        MedianFinder medianFinder = new MedianFinder();
        //["MedianFinder","addNum","findMedian","addNum","findMedian",
        // "addNum","findMedian",
        // "addNum","findMedian",
        // "addNum","findMedian",
        // "addNum","findMedian",
        // "addNum","findMedian",
        // "addNum","findMedian"
        // ,"addNum","findMedian",
        // "addNum","findMedian",
        // "addNum","findMedian"]
        //[[],
        // [6],[],
        // [10],[],
        // [2],[],
        // [6],[],
        // [5],[],
        // [0],[],
        // [6],[],
        // [3],[],
        // [1],[],
        // [0],[],
        // [0],[]]
        medianFinder.addNum(6);    // arr = [1]
        System.out.println(medianFinder.findMedian());

        medianFinder.addNum(10);
        System.out.println(medianFinder.findMedian());

        medianFinder.addNum(2);
        System.out.println(medianFinder.findMedian());

        // [6],[],
        medianFinder.addNum(6);
        System.out.println(medianFinder.findMedian());
        // [5],[],
        medianFinder.addNum(5);
        System.out.println(medianFinder.findMedian());
        // [0],[],
        medianFinder.addNum(0);
        System.out.println(medianFinder.findMedian());
        // [6],[],
        medianFinder.addNum(6);
        System.out.println(medianFinder.findMedian());
        // [3],[],
        medianFinder.addNum(3);
        System.out.println(medianFinder.findMedian());
        // [1],[],
        medianFinder.addNum(1);
        System.out.println(medianFinder.findMedian());
        // [0],[],
        medianFinder.addNum(0);
        System.out.println(medianFinder.findMedian());
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */