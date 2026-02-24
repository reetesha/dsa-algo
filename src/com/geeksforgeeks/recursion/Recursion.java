package com.geeksforgeeks.recursion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Recursion {
    private int fact(int n){

        //int ans=0;
        //The factorial of zero, written as \(0!\), is equal to 1.
        if(n==0 || n==1) return 1;
        //ans = n* fact(n-1);
        return n* fact(n-1);
    }
    private void printnto1(int n){

        if(n==0){
            return;
        }
        System.out.println(n);
        n = n-1;
        printnto1(n);
    }

    private void print1ton(int n){

        if(n==-1){
            return;
        }
        System.out.println(n);
        n=n-1;
        print1ton(n);
    }

    private int countZeros(int[] arr,int n){

        if(n==0) return 0;
        int ctr=0;

        ctr= countZeros(arr,n-1);
        if(arr[n-1]==0) {
            return ctr+1;
        }
        return ctr;
    }
    private int maxNum(int[] arr, int n){

        if(n==0) return 0;
        return Math.max(maxNum(arr,n-1), arr[n-1]);
    }



    public int uniquePaths(int m, int n) {

        if(m==1 || n==1){
            return 1;
        }
        int ans=0;
        ans = uniquePaths(m,n-1)+uniquePaths(m-1,n);
        return ans;
    }


    public double myPow(double x, int n) {
        return binaryExp(x, (long) n);
    }
    public double binaryExp(double x, long n) {
        double ans =1;
        if(n==0) {
            return 1;
        }
        if(n<0) {
            return 1/(binaryExp(x,-1*n));
        }
        if(n%2==1){
            ans=  binaryExp(x,n/2);
            return ans * ans * x;
        } else{
            ans=  binaryExp(x,n/2);
            return ans * ans ;
        }
    }

    public int fib(int n) {

        int ans =0;
        if(n==0|| n==1) {
            return n;
        }
        ans=fib(n-1)+fib(n-2);
        return ans;
    }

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

    public String skipCharwithReturn(int i, int n, String str,char skip, StringBuffer ans){
        if(i==str.length()){
            System.out.println(ans);
            return ans.toString();
        }
        if(str.charAt(i)!=skip){
            ans.append(str.charAt(i));
        }
        skipCharwithReturn(i+1,n,str,skip, ans);
        return ans.toString();
    }

    public String skipCharReturn(int i, int n, String str){
        String ans = new String();

        if(i==n){
            System.out.println(ans);
            return "";
        }
        ans= skipCharReturn(i+1,n,str);
        if(str.charAt(i)=='c'){
            return ans;
        }
        StringBuffer temp = new StringBuffer();
        temp.append(str.charAt(i));
        temp.append(ans);
        return temp.toString();

    }

    public StringBuffer skipChar2(int i, int n, String str){
        StringBuffer ans = new StringBuffer();

        if(i==n){
            System.out.println(ans);
            return new StringBuffer();
        }
        ans= skipChar2(i+1,n,str);
        if(str.charAt(i)=='c'){
            return ans;
        }
        StringBuffer temp = new StringBuffer();
        temp.append(str.charAt(i));
        temp.append(ans);
        return temp;

    }

    public List<String> subSeq(int i, int n, String s, String path, List<String> ans){
        HashSet<String> set = new HashSet<>();
        if (i==n){
            if(!set.contains(path)){
                ans.add(path);
            }

            return ans;
        }
        subSeq(i+1, n, s, path, ans);
        subSeq(i+1, n, s, path+s.charAt(i), ans);
        return ans;
    }
    public List<String> AllPossibleStrings(String s) {
        // Code here
        List<String> ans= new ArrayList<>();

        return subSeq(0, s.length(), s, "", ans);
    }

    /*   public List<List<Integer>> subsets(int[] nums) {
       List<List<Integer>> res= new ArrayList<>();
       subSeq(0, nums.length(), )

       return res;
    }*/
    public List<Integer> subSet(int i, int n, int[] nums, String path, List<Integer> ans){
        HashSet<Integer> set = new HashSet<>();
        /*if (i==n){
            ans.add(path);
            return ans;
        }
        subSeq(i+1, n, nums, path, ans);
        subSeq(i+1, n, nums, path+nums[i], ans);*/
        return ans;
    }
/*    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res= new ArrayList<>();
        List<String> ans= new ArrayList<>();

        return subSeq(0, nums.length, nums, "", ans);
    }*/


    public String removeStars(String s) {

        StringBuilder ans=new StringBuilder();
        removeStarsRecursion(0,s.length(),s, ans);
        return ans.toString();
    }
    public void removeStarsRecursion(int i, int n, String s,StringBuilder ans) {

       if(i==n){
            return;
        }

        if(s.charAt(i)!='*'){
            ans.append(s.charAt(i));
        } else {
            ans.deleteCharAt(ans.length() - 1);
        }
        removeStarsRecursion(i+1,n,s,ans);
    }

    public String removeOccurrences(String s, String part) {
        return "";
    }

    public static void main(String arg[]){
        String s = "daabcbaabcbc", part = "abc";
        System.out.println(new Recursion().removeOccurrences(s, part));

        int [] nums = {1,2,2};
        //List<List<Integer>> ans=new Recursion().subsetsWithDup(nums);

        /*for(List<Integer> an:ans){
            for(Integer a:an){
                System.out.println(a);
            }

        }*/
        String str= "abcd";
        char skip = 'c';
        //System.out.println(new Recursion().subSeq(0,str.length(),str,"",new StringBuffer()));
        /*List<String> ans1=new Recursion().AllPossibleStrings(str);
        for(String an:ans1){
            System.out.println(an);
        }*/
        //new Recursion().skipChar(0,str.length(),str,skip,new StringBuffer());
        //System.out.println(new Recursion().skipCharwithReturn(0,str.length(),str,skip,new StringBuffer()));
        //System.out.println(new Recursion().skipCharReturn(0,str.length(),str));
        //String s="leet**cod*e";
        //String s= s = "erase*****";
        //System.out.println(new Recursion().removeStars(s));
        //System.out.println(new Recursion().skipChar1(0,str.length(),str));
        int [] arr= {2,0,5,0};
        //System.out.println(new Recursion().binaryExp(1.00000,-2147483648));
        //System.out.println(new Recursion().fib(8));
        //System.out.println(new Recursion().uniquePaths(3,7));

        //System.out.println(new Recursion().maxNum(arr,arr.length));
        //System.out.println(new Recursion().countZeros(arr,arr.length));
        //System.out.println(new Recursion().fact(5));
        /*new Recursion().printnto1(10);
        new Recursion().printnto1(10);
        System.out.println(new Recursion().countZeros(arr,arr.length));*/
        //print 1-n

    }
}
