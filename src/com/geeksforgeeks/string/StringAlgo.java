package com.geeksforgeeks.string;

import java.util.HashMap;

public class StringAlgo {
    char firstRep(String S) {
        // your code here
        char res='#';
        HashMap<Character, Integer> map = new HashMap<Character, Integer>();
        for(int i=0;i<S.length();i++){
            if(map.containsKey(S.charAt(i))){
                int count = map.get(S.charAt(i))+1;
                map.put(S.charAt(i),count);
            } else{
                map.put(S.charAt(i),1);
            }
        }
        for(int i=0;i<S.length();i++){
            if(map.get(S.charAt(i)) >1){
                return S.charAt(i);
            }

        }
        return  res;
    }
    public int firstUniqChar(String s) {
        int res=-1;
        HashMap<Character, Integer> map = new HashMap<Character, Integer>();
        for(int i=0;i<s.length();i++){
            if(map.containsKey(s.charAt(i))){
                int count = map.get(s.charAt(i))+1;
                map.put(s.charAt(i),count);
            } else{
                map.put(s.charAt(i),1);
            }
        }
        for(int i=0;i<s.length();i++){
            if(map.get(s.charAt(i)) ==1){
                return i;
            }

        }
        return  res;
    }
    public char repeatedCharacter(String s) {
        char res='#';
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)== s.charAt(i-1)){
                return s.charAt(i);
            }
        }

        HashMap<Character, Integer> map = new HashMap<Character, Integer>();
        for(int i=0;i<s.length();i++){
            if(map.containsKey(s.charAt(i))){
                int count = map.get(s.charAt(i))+1;
                map.put(s.charAt(i),count);
            } else{
                map.put(s.charAt(i),1);
            }
        }
        for(int i=0;i<s.length();i++){
            if(map.get(s.charAt(i)) >1){
                return s.charAt(i);
            }

        }
        return  res;
    }
    public static void main(String arg[]){
        String s= "regzueqr";
        //System.out.println(new StringAlgo().firstRep(s));
        System.out.println(new StringAlgo().repeatedCharacter(s));
    }
}
