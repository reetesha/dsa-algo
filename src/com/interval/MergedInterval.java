package com.interval;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MergedInterval {
 public static void main(String args[]){
     Solution sol = new Solution();
     int nums[][]= {{1,3},{2,6},{8,10},{15,18}};
     //int nums[][]= {{1,4},{4,5}};
     //int nums[][]= {{1,4},{0,4}};
     //int nums[][]= {{1,4},{2,3}};
     //int nums[][]= {{1,10}, {4,5},{6,7},{8,9}};



     sol.merge(nums);
 }


}



class Solution {
    public int[][] merge(int[][] intervals) {
        //Sort interval by start time
        Arrays.sort(intervals, (a,b)-> Integer.compare(a[0], b[0]));

        List<Interval> mergelist = new ArrayList<>();


        int i=0;
       /* while(i<intervals.length){
            while(i<intervals.length-1 && intervals[i+1][0]<=mergeInterval.end){
                if(list.get(i+1).end>mergeInterval.end){
                    mergeInterval.end = list.get(i+1).end;
                }
                i++;
            }
            mergelist.add(mergeInterval);
            i++;
        }
        int [][] result=new int[mergelist.size()][2];
        for(int j=0;j<mergelist.size();j++){
            result[j][0] = mergelist.get(j).start;
            result[j][1] = mergelist.get(j).end;
        }*/
        return new int[0][0];

    }

}
class Interval{
    int start;
    int end;
    Interval(int start, int end){
        this.start=start;
        this.end=end;
    }
}
class MergeInterval {
    int start, end;
    MergeInterval(int start, int end){
        this.start= start;
        this.end= end;
    }
}
