package com.stack;

import java.util.Stack;

public class RemoveAllOccurrences {

    //Using Stack
    /*public String removeOccurrences(String s, String part) {
        Stack<Character> stk = new Stack<>();
        int partLength = part.length();

        //push all the string to stack
        for(int i=0;i<s.length();i++){
            stk.push(s.charAt(i));
            //check the part last element is same or not
            if (stk.size() >= partLength && isFound(part, stk)) {
                for(int k=part.length()-1;k>=0;k--) {
                    if(!stk.isEmpty() && stk.peek()==part.charAt(k)){
                        stk.pop();
                    }
                }
            }
            continue;
            }

        StringBuffer str= new StringBuffer();
        while(!stk.isEmpty()){
            str.append(stk.pop());
        }

        return str.reverse().toString();
    }*/

    //Using Recursion
    public String removeOccurrences(String s, String part) {
        //int idx= part.length();
        int idx= s.indexOf(part);
        if(idx==-1){
            return s;
        }
        s= s.substring(0, idx)+s.substring(idx+part.length());
        return removeOccurrences(s,part);
    }
    private static boolean isFound(String part, Stack<Character> stk) {
        boolean found=false;
        Stack<Character> temp = new Stack<>();
        temp.addAll(stk);
        for(int j = part.length()-1; j>=0; j--) {
            //Temp stack
            if(!temp.isEmpty() && temp.peek()== part.charAt(j)){
                temp.pop();
                found=true;
            }else{
                return false;
            }
            }
        return found;
    }

    public static void main(String arg[]){
        String s = "daabcbaabcbc", part = "abc";
        //String s = "axxxxyyyyb", part = "xy";
        //String s = "a", part = "aa";
        //String s = "gjzgbpggjzgbpgsvpwdk", part="gjzgbpg";
       // String s = "ixcupqoixcupqokevnpokevnpoknqywmlhevgc", part="ixcupqokevnpo";
        System.out.println(new RemoveAllOccurrences().removeOccurrences(s,part));
    }
}
