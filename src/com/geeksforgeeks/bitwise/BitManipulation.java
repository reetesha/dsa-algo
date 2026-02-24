package com.geeksforgeeks.bitwise;

public class BitManipulation {


    //1. Given a number find if its is even or odd
    //LSB Least Significiant digit & 1 ===1 --> Means even number
    boolean isEven(int n){
        return !((n & 1)==1);
    }

    //2. Given an array containing all the numbers coming 2/even numbers of times, only one numbers n is appearing once, find that number
    int numNotTwice(int[] arr){
        int result=0;
        for(int i=0;i<arr.length;i++){
            result=result ^ arr[i];
        }
        return result;
    }

    //3. find if ith bit is set of not
    int findIBitSet(int n,int i){

        int mask = 1<<i;
        int res= (mask & n);
        return res;

    }

    //4. set the ith bit

    //5. n unique & other odd numbers of times

    //6. Magic Number Amazon

    //7. number of digit in base b


    public static void main(String arg[]){
        System.out.println(new BitManipulation().isEven(212));
        int arr[]= {2,1,2,3,1,4,4};
        System.out.println(new BitManipulation().numNotTwice(arr));
        //int [] a= {}
        System.out.println(new BitManipulation().findIBitSet(4,1));
    }
}
