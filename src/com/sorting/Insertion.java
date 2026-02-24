package com.sorting;

import java.util.Arrays;
/*
Mental Model to Remember. Think:
1. Sorted part on left
2. Pick next element
3. Shift bigger elements
4. Insert element

Or simply:
Insert into sorted portion

Simple Way to Remember All 3 Sorting
Think of sorting numbers like this:
- Bubble  → push biggest to the end
- Selection → pull smallest to the front
- Insertion → insert into sorted part
 */
public class Insertion {

    static void insertionSort(int [] a){
        if(a==null || a.length<2) return;
        int n= a.length;
        for(int i=1;i<n;i++){
            int temp=a[i];
            int j=i-1;
            while(j>=0 && temp<a[j]){
                    a[j+1]= a[j];
                    j--;
                }
                a[j+1] = temp;
            }
        }
    public static void main(String args[]){
        int[] arr={1,2,3,4,5,6,7,9,8};
        insertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
