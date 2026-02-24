package com.longestcommon;

public class LongestCommonPrefix {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length==0){
            return "";
        }
        StringBuilder longestCommonPrefix=new StringBuilder();
        int n= strs.length;

        //1. Vertical scanning and matching index one by one.
        for(int i=0;i<strs[0].length();i++){
            char c= strs[0].charAt(i);

            for(int j=1;j<strs.length;j++){
                if(i==strs[j].length() || strs[j].charAt(i)!=c){
                    return strs[0].substring(0,i);
                }
            }
        }
        return strs[0];

    }
    public static void main(String arg[]){
        //String strs[] = {"flower","flow","flight"};
        //String strs[] = {"dog","racecar","car"};
        //String strs[] = {"a"};
       //String strs[] = {"",""};
        String strs[] = {"ab", "a"};
        //String strs[] = {"flower","flower","flower","flower"};
        //String strs[] = {"cir","car"};
        //String strs[] = {"a","a","b"};
        System.out.println(new LongestCommonPrefix().longestCommonPrefix(strs));

    }
}
