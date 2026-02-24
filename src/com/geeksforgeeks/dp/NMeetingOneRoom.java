package com.geeksforgeeks.dp;

import java.util.Arrays;

public class NMeetingOneRoom {
    public int maxMeetings(int start[], int end[]) {
        int n = start.length;
        int meetings[][]= new int[start.length][2];
        for(int i=0;i<meetings.length;i++){
            meetings[i][0]=start[i];
            meetings[i][1]=end[i];
        }
        Arrays.sort(meetings, (a,b)->a[1]-b[1]);

        int count =0;
        int lastEnd=-1;
        for(int i=0;i<n;i++){
            int s= meetings[i][0];
            int e= meetings[i][1];
            if(s>lastEnd){
                count++;
                lastEnd=e;
            }
        }
        return count;
    }
}
