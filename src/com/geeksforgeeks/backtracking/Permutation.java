package com.geeksforgeeks.backtracking;

import java.util.ArrayList;
import java.util.List;

public class Permutation {

    void permutation(String s){
        List<String> ans = new ArrayList<>();
        String path="";
        permute(s, path, ans);
        System.out.println(ans);
    }
    void permute(String s, String path, List<String> ans){
        if(s.length()==0){
            ans.add(path);
            return;
        }
        for(int i=0;i<s.length();i++){
            String newS= s.substring(0,i)+s.substring(i+1,s.length());
            String newPath= path+s.charAt(i);
            permute(newS, newPath, ans);
        }
    }
    public static void main(String arg[]){
        int[][] maze = {
                {1, 0, 0, 0},
                {1, 1, 0, 1},
                {1, 1, 0, 0},
                {0, 1, 1, 1}
        };
        new BacktrackingDS().permutation("abc");

    }
}
