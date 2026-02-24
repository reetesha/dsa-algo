package com.leetcode.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class BinarySrch {

    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;

        int max = 0;
        for(int pile:piles){
            max = Math.max(max,pile);
        }

        int l=1, r=max;
        int hours=0, mid=0;
        int res= r;

        while(l<=r){
            mid=(l+r)/2;
            hours =0;
            for(int i=0;i<n;i++){
                hours+= Math.ceil((double)piles[i]/mid);
            }
            if(hours<=h){
                res= Math.min(res,mid);
                r=mid-1;
            }else{
                l=mid+1;
            }
    }
    return res;
    }

    public int maxSubArray(int[] nums) {
        int curMax=nums[0],max=nums[0];

        int l=0;
        for(int r=1;r<nums.length;r++){
            curMax= curMax+nums[r];
            curMax = Math.max(curMax, nums[r]);
            //max = Math.max(curMax, max);
        }
        return max;
    }
    public static void main(String arg[]){
        //int[] piles = {3,6,7,11}; int h = 8;
        //int[] piles = {30,11,23,4,20}; int h = 5;
        //int[] piles = {312884470}; int h=312884469;
        //int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
        //System.out.println(new BinarySrch().maxSubArray(nums));
        //int[] piles = {805306368,805306368,805306368};int h = 1000000000;
        //System.out.println(new BinarySrch().minEatingSpeed(piles,h));

        TimeMap timeMap = new TimeMap();
        /*timeMap.set("foo","bar",1);//[, "bar", 1]
        timeMap.set("foo","bar1",3);//[, "bar", 1]
        System.out.println(timeMap.get("foo", 1));
        System.out.println(timeMap.get("foo", 3));         // return "bar", since there is no value corresponding to foo at timestamp 3 and timestamp 2, then the only value is at timestamp 1 is "bar".
        timeMap.set("foo", "bar2", 4); // store the key "foo" and value "bar2" along with timestamp = 4.
        System.out.println(timeMap.get("foo", 4));         // return "bar2"
        System.out.println(timeMap.get("foo", 5));        // return "bar2"*/

       /* timeMap.set("love","high",10);//[, "bar", 1]
        timeMap.set("love","low",20);//[, "bar", 1]
        System.out.println("1="+timeMap.get("love", 5));
        System.out.println("2="+timeMap.get("love", 10));
        System.out.println("3="+timeMap.get("love", 15));
        System.out.println("4="+timeMap.get("love", 20));
        System.out.println("5="+timeMap.get("love", 25));*/
        timeMap.set("a","bar",1);
        timeMap.set("x","b",3);
        System.out.println("1="+timeMap.get("b", 3));
        timeMap.set("foo","bar2",4);
        System.out.println("2="+timeMap.get("foo", 4));
        System.out.println("3="+timeMap.get("foo", 5));

    }

}
class TimeKeyValue{
    public TimeKeyValue(String value, int time) {
        this.value = value;
        this.time = time;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    String value;
    int time;
}
class TimeMap {
    HashMap<String, ArrayList<TimeKeyValue>> map;
    ArrayList<TimeKeyValue> list;
    public TimeMap() {
        this.map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        ArrayList<TimeKeyValue>  list= map.get(key);

        if(!map.containsKey(key)){
            list = new ArrayList<>();
        }

        TimeKeyValue tkv= new TimeKeyValue(value,timestamp);
        list.add(tkv);

        map.put(key, list);
    }

    public String get(String key, int timestamp) {
        ArrayList<TimeKeyValue>  list= map.get(key);
        if(list==null){
            return "";
        }
        return binarySearch(list, timestamp);
    }
    public String binarySearch(ArrayList<TimeKeyValue>  list,int target){
        int l=0,r=list.size()-1;
        if(list.get(l).getTime()>target){
            return "";
        }
        while(l<=r){
            int mid= l+(r-l)/2;
            int time=list.get(mid).getTime();

            if(time==target){
                return  list.get(mid).getValue();
            }
            if(target>list.get(mid).getTime()){
                l=mid+1;
            }else{
                r=mid-1;
            }
        }

        return list.get(l-1).getValue();
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */
