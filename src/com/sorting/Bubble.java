package com.sorting;

import java.util.Arrays;
/*
Mental Model- Think: “Largest element bubbles to the end”
Imagine air bubbles in water:
Bigger bubbles rise to the top slowly.
In bubble sort, the largest number moves to the right end step by step.
One-Line Memory Trick: “Largest element bubbles to the end each pass.”
 */
public class Bubble {

    void bubbleSort(int [] arr){
        if(arr==null || arr.length<2) return ;

        int n=arr.length;
        for(int i=0;i<n-1;i++){
            boolean swapped=false;
            for(int j=0;j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    swap(arr, j,j+1);
                    swapped=true;
                }
            }
            if(!swapped) break;
        }
    }

    private void swap(int[] arr,int i, int j) {
        int temp = arr[i];
        arr[i]= arr[j];
        arr[j]= temp;
    }

    public static void main(String args[]){
        int[] arr = {9,8,7,6,5,4,3,2,1};
        new Bubble().bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
