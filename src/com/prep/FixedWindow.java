package com.prep;

public class FixedWindow {

    public  static void main(String[] args) {
        int arr[]={2,3,5,9,4,7,6,8,1};
        int k=3;
        System.out.println(new FixedWindow().fixedWindow(arr,k));
    }
    int fixedWindow(int[] arr,int k) {
        int j=0, maXSum=0,currentSum=0;

        for(int i=0;i<arr.length-1;i++) {
            if(i<k){
                currentSum=currentSum+arr[i];
            }
            else{
                if(maXSum<currentSum){
                    maXSum=currentSum;
                }
                currentSum=currentSum -arr[i-k];
                currentSum=currentSum+arr[i];
            }
        }
        return maXSum;
    }
}
