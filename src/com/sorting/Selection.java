package com.sorting;

import java.util.Arrays;
/*
Mental Model. Think: “Find the smallest and put it in front”
Imagine selecting the smallest item from a pile and placing it in order.

 */
public class Selection {
    static void selectionSort(int [] a){
        if(a==null || a.length<2) return;

        int n=a.length;
        for(int i=0;i<n-1;i++){
            int minIndex=i;
            for(int j=i+1;j<n;j++){
                if(a[j]<a[minIndex]){
                    minIndex=j;
                }
            }
            if(minIndex!=i){
                swap(a, i, minIndex);
            }
        }
    }
    static void swap(int[] a, int i, int j){
        int temp=a[i];
        a[i]=a[j];
        a[j]=temp;
    }
    public static void main(String args[]){
        int[] a={1,2,3,4,5,6,7,9,8};
        selectionSort(a);
        System.out.println(Arrays.toString(a));
    }
}
