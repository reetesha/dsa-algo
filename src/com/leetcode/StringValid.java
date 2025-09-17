package com.leetcode;

import java.util.HashMap;
import java.util.Stack;

public class StringValid {

    /*public boolean isAnagram(StringAlgo s, StringAlgo t) {
        if (s.length() != t.length()) return false;
        int[] counter = new int[26];


    for(int i=0;i<s.length();i++){
        counter[s.charAt(i) - 'a']++;
        counter[t.charAt(i) - 'a']--;
    }

    for(int count : counter) {
        if(count != 0)  return false;
    }
    return true;
    }*/

/*    public boolean isValid(StringAlgo s) {
        HashMap<StringAlgo, StringAlgo> map = new HashMap<>();
        map.put(")", "(");
        map.put("]", "[");
        map.put("}", "{");

        Stack<StringAlgo> stack = new Stack<>();
        for(Character c : s.toCharArray()){
            if(c == '(' || c == '{' || c == '['){
                stack.push(c.toString());
            } else{
                if(stack.isEmpty()) return false;
                StringAlgo pop = stack.pop();
                if(! (map.get(c.toString()).equals(pop)) ) {
                    return false;
                }
            }


        }
        return stack.isEmpty();
    }*/

/*    public boolean isPalindrome(StringAlgo s) {

        //Only Alphabate
        //remove space , and other specials characters
        //Ignore case
        for(int i=0, j=s.length()-1; i<j; i++, j--){
            while(i<j && !Character.isLetterOrDigit(s.charAt(i))){
                i++;
            }
            while(i<j && !Character.isLetterOrDigit(s.charAt(j))) {
                j--;
            }
            if(Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {
                return false;
            }
        }

        return true;
    }*/


    public static void main(StringAlgo[] args) {
        //StringAlgo s = "A man, a plan, a canal: Panama";
        //String s = "race a car";
        //System.out.println(new StringValid().isPalindrome(s));
        //String s = "()";
        //String s = "([)]";
        //String s = "()[]{}";
        //String s = "(]";
        //String s= "([])";
        //String s= "[";
        //String s= "((";

        //System.out.println(new StringValid().isValid(s ));

        //System.out.println(new StringValid().isAnagram("a", "ab"));

    }
}
