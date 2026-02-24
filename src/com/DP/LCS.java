package com.DP;

public class LCS {
    /*public int longestCommonSubsequence(String text1, String text2) {
        int count=0;
        int index=-1;
        int maxCount=0;
        if(text1.length()>text2.length()){
           String temp= text1;
           text1=text2;
           text2=temp;
        }
        for(int i=0;i< text1.length();i++){
            for(int j=0;j< text2.length();j++){
                if(text1.charAt(i)==text2.charAt(j)){
                    if(index!=-1 && (j<index || index>i)){
                        maxCount = Math.max(maxCount,count);
                        count=0;
                    }else {
                        count++;
                        index = j;
                    }
                }
            }
        }
        return Math.max(maxCount,count);
    }*/

    public int longestCommonSubsequence(String text1, String text2) {

        int dp[][] = new int[text1.length()+1][text2.length()+1];

        for(int i=1;i<=text1.length();i++){
            for(int j=1;j<=text2.length();j++){
                if(text1.charAt(i-1)==text2.charAt(j-1)){
                    dp[i][j] = 1+dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]) ;
                }
            }
        }
    return dp[text1.length()][text2.length()];
    }
    public static void main(String arg[]){
       //String text1 = "abcde", text2 = "ace";
        //String text1 = "abc", text2 = "abc";
        //String text1 = "ezupkr", text2 = "ubmrapg";
        //String text1 = "bsbininm", text2 = "jmjkbkjkv";
        String text1 = "oxcpqrsvwf", text2 = "shmtulqrypy";
        System.out.println(new LCS().longestCommonSubsequence(text1,text2));
    }
}
