package com.geeksforgeeks.recursion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class SkipCharacter {
    public void skipChar(int i, int n, String str,char skip, StringBuffer ans){
        if(i==str.length()){
            System.out.println(ans);
            return;
        }
        if(str.charAt(i)!=skip){
            ans.append(str.charAt(i));
        }
        skipChar(i+1,n,str,skip, ans);
    }


    public static void main(String arg[]){
        String str= "abcdcc";
        char skip = 'c';
        StringBuffer ans = new StringBuffer();
        new SkipCharacter().skipChar(0, str.length(), str, skip,ans);
    }
}
