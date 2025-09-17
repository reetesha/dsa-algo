package com.leetcode;

import java.util.HashSet;

public class MathGeometry {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] != 9) {
                digits[i]++;
                return digits;
            }else{
                digits[i] = 0;
            }

        }
        if(digits[0]==0){
            int[] arry=new int[digits.length+1];
            arry[0]=1;
            digits=arry;
        }
        return digits;
    }

    public int getnextNum(int n){
        int totalSum=0;
        int length=n;
        while(n>0){
            int digit= n%10;
            totalSum+= digit*digit;
            n=n/10;
        }
        return totalSum;
    }

    public boolean isHappySet(int n) {
        if(n==1) return true;

        HashSet<Integer>  set= new HashSet<Integer>();
        boolean isHappy=false;
        while(!isHappy) {
            n = getnextNum(n);
            if(n==1) return true;
            if(set.contains(n)) {
                return false;
            }
            else {
                set.add(n);
            }
        }
        return false;
    }

    public boolean isHappySlowFastRunner(int n) {
        if(n==1) return true;
        int slow=n;
        int fast=getnextNum(n);

        while(slow!=fast) {
            slow = getnextNum(slow);
            //move fast 2 times
            fast = getnextNum(fast);
            fast = getnextNum(fast);

        }
        if(fast==1) return true;

        return false;
    }

    public  static void main(StringAlgo arg[]){
        //int digits[] = {1,2,3};
        int digits[] = {4,3,2,1};
        System.out.println(new MathGeometry().isHappySlowFastRunner(2));

//        int res[]= new MathGeometry().plusOne(digits);
//        for(int i=0;i<res.length;i++){
//            System.out.print(res[i]+" ");
//        }

    }
}
