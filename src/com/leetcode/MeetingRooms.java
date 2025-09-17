package com.leetcode;

import java.util.Arrays;

public class MeetingRooms {
    public boolean canAttendMeetings(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        for (int i = 0; i <intervals.length-1; i++) {
            System.out.println(intervals[i][1]);
            System.out.println(intervals[i+1][0]);
            if(intervals[i][1] >intervals[i+1][0]) {
                return false;
            }
        }
        return true;
    }
    public static void main(StringAlgo[] args) {
        int[][] array = new int[][]{
                {7,10},
                {2,4}
        };
        System.out.println(new MeetingRooms().canAttendMeetings(array));

    }
}
