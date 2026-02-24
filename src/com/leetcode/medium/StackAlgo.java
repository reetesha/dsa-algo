package com.leetcode.medium;

import java.util.*;
import java.util.Arrays;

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

    public List<String> generateParenthesis(int n) {
        // only add open pararenthesis if open <n
        // only add a closing parathensis if closed< open
        // valud IIF open == closed ==n
        List<String> res= new ArrayList<>();
        backtracking(res, new StringBuilder(), 0,0, n);
        return res;
    }
    public void backtracking(List<String> res, StringBuilder cur, int open, int close, int max){

        if(cur.length()==max*2){
            res.add(cur.toString());
            return;
        }
        if(open<max){
            cur.append("(");
            backtracking(res, cur, open+1, close, max);
            cur.deleteCharAt(cur.length()-1);
        }
        if(close<open){
            cur.append(")");
            backtracking(res, cur, open, close+1, max);
            cur.deleteCharAt(cur.length()-1);
        }
    }

    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int [] res= new int[n];
        Stack<Integer> stk = new Stack<>();

        for(int i=n-1;i>=0;i--){
            while(!stk.isEmpty() && temperatures[i] >= temperatures[stk.peek()]){
                stk.pop();
            }
            if(!stk.isEmpty()){
                res[i] = stk.peek()-i;
            }
            stk.push(i);
        }
        return res;
    }

    public int carFleet(int target, int[] position, int[] speed) {

        int n = position.length;
        double [][] cars = new double[n][2];

        for(int i=0;i<n;i++){
            cars[i][0] = position[i];
            cars[i][1] = (double)(target-position[i])/speed[i];
        }
        Arrays.sort(cars, (a,b)-> Double.compare(b[0], a[0]) );
        int count =0;
        double prePosition=0;
        for(double[] car:cars){

            if(car[1]>prePosition){
                count++;
                prePosition = car[1];
            }
        }
        return count;
    }

    public int largestRectangleArea(int[] heights) {
        int [] r = new int[heights.length];

        Stack<Integer> stk = new Stack<>();
        //Right smaller
        for(int i=heights.length-1;i>=0;i--){
            while(stk.size()>0 && heights[stk.peek()]>=heights[i]){
                stk.pop();
            }
            if(stk.size()==0){
                r[i] = heights.length;
            }else{
                r[i] = stk.peek();
            }
            stk.push(i);
        }
        stk.clear();

        //Left smaller
        int [] l = new int[heights.length];
        for(int i=0;i<heights.length;i++){
            while(stk.size()>0 && heights[stk.peek()]>=heights[i]){
                stk.pop();
            }
            if(stk.size()==0){
                l[i] = -1;
            }else{
                l[i] = stk.peek();
            }
            stk.push(i);
        }

        int maxArea=0,currArea=0;
        for(int i=0;i<heights.length;i++){
            currArea = heights[i]*(r[i]-l[i]-1);
            maxArea = Math.max(currArea, maxArea);
        }

        return maxArea;
    }
    public static void main(String arg[]){
        //int [] heights = {2,1,5,6,2,3};
        int [] heights = {2,4};
        System.out.println(new StackAlgo().largestRectangleArea(heights));
        /*int target = 12;
        int [] position = {10,8,0,5,3}, speed = {2,4,1,1,3};*/
        /*int target = 10;
        int []position = {6,8}, speed = {3,2};*/
        //System.out.println(new StackAlgo().carFleet(target, position, speed));
        /*int []temperatures = {73,74,75,71,69,72,76,73};
        int [] res= new StackAlgo().dailyTemperatures(temperatures);
        for(Integer re:res){
            System.out.println(re);
        }*/
        /*List<String> res= new StackAlgo().generateParenthesis(3);
        for(String str:res){
            System.out.println(str);
        }*/

        //String tokens[] = {"2","1","+","3","*"};
        //String tokens[] = {"4","13","5","/","+"};
        //String tokens[] = {"18"};
        //String tokens[] = {"4","3","-"};
        /*String tokens[] = {"-78","-33","196","+","-19","-","115","+","-","-99",
                "/","-18","8","*","-86","-","-","16","/","26","-14","-","-","47",
                "-","101","-","163","*","143","-","0","-","171","+","120","*",
                "-60","+","156","/","173","/","-24","11","+","21","/","*","44",
                "*","180","70","-40","-","*","86","132","-84","+","*","-",
                "38","/","/","21","28","/","+","83","/","-31","156","-",
                "+","28","/","95","-","120","+","8","*","90","-","-94",
                "*","-73","/","-62","/","93","*","196","-","-59","+",
                "187","-","143","/","-79","-89","+","-"};
       */
     // System.out.println(new StackAlgo().evalRPN(tokens));
    }
}
