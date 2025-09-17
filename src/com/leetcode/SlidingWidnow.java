package com.leetcode;

import java.util.*;

public class SlidingWidnow {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()){
            return false;
        }

        int l=0;

        HashMap<Character, Integer> map1 = new HashMap<>();
        for(Character ch:s1.toCharArray()){
            if(map1.containsKey(ch)){
                map1.put(ch,map1.get(ch)+1);
            } else{
                map1.put(ch,1);
            }
        }

        HashMap<Character, Integer> map2 = new HashMap<>();
        for(int i=0;i<s1.length();i++){
            if(map2.containsKey(s2.charAt(i))){
                map2.put(s2.charAt(i),map2.get(s2.charAt(i))+1);
            } else{
                map2.put(s2.charAt(i),1);
            }
        }
        if ( compareMap(map1,map2)) {
            return true;
        }

        for(int i=s1.length();i<s2.length();i++){
            if(map2.containsKey((s2.charAt(i)))) {
                map2.put(s2.charAt(i),map2.get(s2.charAt(i))+1);
            }else{
                map2.put(s2.charAt(i),1);
            }
            map2.put(s2.charAt(l),map2.get(s2.charAt(l))-1);

            if(map2.get(s2.charAt(l)) ==0){
                map2.remove(s2.charAt(l));
            }
            l++;
            if ( compareMap(map1,map2)) {
                return true;
            }

        }
        return false;
    }
   public boolean checkInclusion1(String s1, String s2) {
        if (s1.length() > s2.length())
            return false;
        HashMap<Character, Integer> s1map = new HashMap<>();

        for (int i = 0; i < s1.length(); i++)
            s1map.put(s1.charAt(i), s1map.getOrDefault(s1.charAt(i), 0) + 1);

        for (int i = 0; i <= s2.length() - s1.length(); i++) {
            HashMap<Character, Integer> s2map = new HashMap<>();
            for (int j = 0; j < s1.length(); j++) {
                s2map.put(s2.charAt(i + j), s2map.getOrDefault(s2.charAt(i + j), 0) + 1);
            }
            if (matches(s1map, s2map))
                return true;
        }
        return false;
    }

    public boolean matches(HashMap<Character, Integer> s1map, HashMap<Character, Integer> s2map) {
        for (char key : s1map.keySet()) {
            if (s1map.get(key) - s2map.getOrDefault(key, -1) != 0)
                return false;
        }
        return true;
    }

    public boolean checkInclusion3(String s1, String s2) {
        if (s1.length() > s2.length())
            return false;
        int[] s1arr = new int[26];
        int[] s2arr = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            s1arr[s1.charAt(i) - 'a']++;
            s2arr[s2.charAt(i) - 'a']++;
        }

        int count = 0;
        for (int i = 0; i < 26; i++) {
            if (s1arr[i] == s2arr[i])
                count++;
        }

        for (int i = 0; i < s2.length() - s1.length(); i++) {
            int r = s2.charAt(i + s1.length()) - 'a', l = s2.charAt(i) - 'a';
            if (count == 26)
                return true;
            s2arr[r]++;
            if (s2arr[r] == s1arr[r]) {
                count++;
            } else if (s2arr[r] == s1arr[r] + 1) {
                count--;
            }
            s2arr[l]--;
            if (s2arr[l] == s1arr[l]) {
                count++;
            } else if (s2arr[l] == s1arr[l] - 1) {
                count--;
            }
        }
        return count == 26;
    }


    public boolean compareMap(HashMap<Character, Integer> map1,HashMap<Character, Integer> map2){
        for(Map.Entry<Character, Integer> entry:map1.entrySet()){
            if(!map2.getOrDefault(entry.getKey(),0).equals(entry.getValue())){
                return false;
            }
        }
        return true;
    }
    /*public boolean compareMap(HashMap<Character, Integer> map1,HashMap<Character, Integer> map2){
        for (char key : map1.keySet()) {
            if (map1.get(key) - map2.getOrDefault(key, -1) != 0)
                return false;
        }
        return true;
    }*/


    public int [] maxSlidingWindow2(int [] nums, int k) {
        int res[]=new int[nums.length-k+1];

        for(int j=0;j<nums.length-k+1;j++){
            int maxWin= Math.max(nums[j],Integer.MIN_VALUE) ;
            for(int i=j+1;i<(k+j) && i<nums.length;i++){
                if(nums[i]>nums[i-1]){
                    maxWin = nums[i];
                }
            }
            res[j] = maxWin;

        }
        return res;
    }

    public int [] maxSlidingWindow(int [] nums, int k) {
        int res[]=new int[nums.length-k+1];
        Deque<Integer> dque = new ArrayDeque<>();
        int count=0;
        for(int i=0;i<nums.length;i++) {
            //pop smaller value from q
            while (!dque.isEmpty() && nums[dque.getLast()] < nums[i]) {
                dque.removeLast();
            }

            dque.add(i);

            //remove left value from window
            if (dque.getFirst() + k == i) {
                dque.removeFirst();
            }
            if (i >= k - 1) {
                res[count++] = nums[dque.getFirst()];
            }
        }
            return res;
    }
    public static void main(String arg[]){
        //int nums[] = {1,3,-1,-3,5,3,6,7};
        //int k = 3;

        int nums[] = {8,7,6,9};
        int k = 2;
        int result[]= new SlidingWidnow().maxSlidingWindow(nums,k);
        for(Integer i:result){
            System.out.println(i);
        }
        /*String s1 = "ab";
        String s2 = "eidboaoo";
        System.out.println(new SlidingWidnow().checkInclusion(s1,s2));*/
        //System.out.println(new SlidingWidnow().checkInclusion1(s1,s2));
    }
}
