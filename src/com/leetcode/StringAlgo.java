package com.leetcode;

import java.util.HashMap;
import java.util.HashSet;

public class StringAlgo {


    public int lengthOfLongestSubstring(String s) {
        int left=0, maxCount=0;
        HashSet<Character> map = new HashSet<>();

        for (int right=0;right<s.length();right++){

            while(map.contains(s.charAt(right))){
                map.remove(s.charAt(left));
                left++;
            }

            map.add(s.charAt(right));
            maxCount=Math.max(right-left+1, maxCount);
        }
        return maxCount;
    }

    public int characterReplacement(String s, int k) {

        int  left=0, maxFreq=0, charNeedToChange=0, maxWindow=0;
        HashMap<Character, Integer> map = new HashMap();
        for(int right=0;right<s.length();right++){
            if(map.containsKey(s.charAt(right))){
                map.put(s.charAt(right), map.get(s.charAt(right))+1);
            }else{
                map.put(s.charAt(right), 1);
            }
            maxFreq = Math.max(maxFreq,map.get(s.charAt(right)));

            int windowSize=right-left+1;
            charNeedToChange= windowSize -maxFreq;
            if(charNeedToChange>k){
                map.put(s.charAt(left),map.get(s.charAt(left))-1);
                left++;
            }
            windowSize = right-left+1;
            maxWindow = Math.max(maxWindow, windowSize);
        }
        return maxWindow;
    }

    public static void main(String arg[]){
        //String s = "ABAB";
        //int k = 2;
        /*String s = "AABABBA";
        int k = 1;*/
        //String s="ABAA";
        String s="AABABBA";
        int k = 1;
        System.out.println(new StringAlgo().characterReplacement(s,k));


        //String s="abcabcbb";
        //String s="bbbbb";
        //String s="pwwkew";


        //String s="tmmzuxt";
        //String s="ohvhjdml";
        //String s="dvdf";
        //System.out.println(new StringAlgo().lengthOfLongestSubstring(s));

    }
}
