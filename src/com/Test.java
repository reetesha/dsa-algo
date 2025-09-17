package com;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Test {
    public boolean isPalindrome(String s) {
        if(s.length()==0) return false;
        if(s.length()==1) return true;
        int l=0, r= s.length()-1 ;

        while(l<r) {
            if (s.charAt(l) == s.charAt(r)) {
                l++;
                r--;
            } else {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String s = "aab";
        System.out.println(new Test().isPalindrome(s));
    }

    //Revers a String
    public String reverseString(String s) {
        String reverse=""; //Draw Back : space complexity o n;
        StringBuilder sb=new StringBuilder(s);
        for(int i=0;i<s.length();i++){
            //reverse+=s.charAt(s.length()-i);
            sb.append(s.charAt(s.length()-i));
        }
        return reverse;
    }

    // { { ) }}]
    public boolean validParentheses(String s) {
        HashMap<Character, Character> map= new HashMap<>();
        map.put(')', '(');
        map.put('}', '{');
        map.put(']', '{');

        //Handle edge cases
        if(s.length()==0) return false;
        if(s.length()==1) return false;

        Stack<Character> stack=new Stack<>();

        for(int i=0;i<s.length();i++){

            //If we counter closing bracket.
            if(map.containsKey(s.charAt(i))){

                if(!stack.pop().equals(map.get(s.charAt(i)))){
                    return false;
                }
                else {
                    stack.push(s.charAt(i));//Keep adding all the value for the opening brackets
                }
            }
        }
        return true;
    }

    // Design hasHmap -
    //2 function we expose
    //Put - K, v, All are string...
    //get key,

    //Tree Traversal
//                  1
//            2		     3
//          4	5      6  7
//

    public void traversal(Node root){
        Queue<Node> queue=new LinkedList<>();
        queue.add(root);
        if(root==null) return;

        while(queue.size()>0){
            Node curr=queue.poll();
            System.out.println(curr.value);
            queue.add(curr.left);
            queue.add(curr.right);
        }
    }
}

class Node{
    String value;
    Node left;
    Node right;
    Node(String value){
        this.value=value;
        this.left=null;
        this.right=null;
    }
}