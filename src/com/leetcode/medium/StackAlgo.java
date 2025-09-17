package com.leetcode.medium;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Stack;

public class StackAlgo {

    public int evalRPN(String[] tokens) {
        if(tokens.length==1) {
            return Integer.parseInt(tokens[0]);
        }
        Stack<String> stk = new Stack<>();
        //The valid operators are '+', '-', '*', and '/'.
        HashSet<String> validOperators = new HashSet<>();
        validOperators.add("+");
        validOperators.add("-");
        validOperators.add("*");
        validOperators.add("/");
        int res=Integer.MIN_VALUE;
        for(String token:tokens){
            if(validOperators.contains(token)){
                int num1 = Integer.parseInt(stk.pop());
                int num2 = Integer.parseInt(stk.pop());
                // Perform the calculation based on the operator
                switch (token) {
                    case "+":
                        res= num1 + num2;
                        stk.add(String.valueOf(res));
                        continue;
                    case "-":
                        res=  num2 - num1;
                        stk.add(String.valueOf(res));
                        continue;
                    case "*":
                        res=  num1 * num2;
                        stk.add(String.valueOf(res));
                        continue;
                    case "/":
                        // Handle division by zero
                        if (num1 == 0) {
                            System.out.println("Error: Division by zero.");
                            return 0;
                        }
                        res=  num2 / num1;
                        stk.add(String.valueOf(res));
                        continue;
                    default:
                        res=  0; // Should not happen
                        stk.add(String.valueOf(res));
                        continue;
                }

            }
            stk.add(token);
        }
        return Integer.parseInt(stk.pop());
    }
    public static void main(String arg[]){
        //String tokens[] = {"2","1","+","3","*"};
        //String tokens[] = {"4","13","5","/","+"};
        //String tokens[] = {"18"};
        //String tokens[] = {"4","3","-"};
        String tokens[] = {"-78","-33","196","+","-19","-","115","+","-","-99",
                "/","-18","8","*","-86","-","-","16","/","26","-14","-","-","47",
                "-","101","-","163","*","143","-","0","-","171","+","120","*",
                "-60","+","156","/","173","/","-24","11","+","21","/","*","44",
                "*","180","70","-40","-","*","86","132","-84","+","*","-",
                "38","/","/","21","28","/","+","83","/","-31","156","-",
                "+","28","/","95","-","120","+","8","*","90","-","-94",
                "*","-73","/","-62","/","93","*","196","-","-59","+",
                "187","-","143","/","-79","-89","+","-"};




        System.out.println(new StackAlgo().evalRPN(tokens));
    }
}
