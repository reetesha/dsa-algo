package com.leetcode.medium;

public class StringAlgo {
    public String reverseWithSpacesIntact(String S) {
        int l=0, r=S.length()-1;
        char ch[]=S.toCharArray();
        while(l<r){
            if(ch[l]==' '){
                l++;
            }
            else if(ch[r]==' '){
                r--;
            }
            //swap the last ad first character
            else{
                char temp = ch[l];
                ch[l] = ch[r];
                ch[r] = temp;
                l++;r--;
            }

        }
        return new String(ch);
    }
    public String reverseWords(String s) {
        String[] arr= s.split(" ");
        StringBuilder strBuilder = new StringBuilder();
        if(arr[arr.length-1]!= ""){
            strBuilder.append(arr[arr.length-1]);
        }
        for(int i=arr.length-2;i>=0;i--){
            if(arr[i]== ""){
                continue;
            }
            strBuilder.append(" ");
            strBuilder.append(arr[i]);
        }

        return strBuilder.toString();

    }
    public static void main(String arg[]){
        //String s = "  hello world  ";
        String s = "a good   example";
        //String s = "the sky is blue";
       // String s = "Help others";
        //String s = "xg kn u ff vr j";
        System.out.println("Start'="+new StringAlgo().reverseWords(s)+"=End");
        //System.out.println(new StringAlgo().reverseWithSpacesIntact(s));
    }
}
