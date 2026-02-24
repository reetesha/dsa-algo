package com.geeksforgeeks.math;

public class isPrime {
    public boolean isPrime(int n){
        boolean result=true;
        for(int i=2;i<n;i++){
            if(n%i==0){
                result = false;
            }
        }
        return result;
    }

    public int[] sieve(int n) {
        // code here
        int result[]=new int[n];
        //int i=2,j=0;
        Boolean ans[]= new Boolean[n];
        for(int i=2;i*i<n;i++){
            for(int j=i*2;j<=n;j=i+2){
                ans[j] = true;
            }
        }
        int count=0;
        for(int k=0;k<ans.length;k++){
            if(ans[k] == true){
                result[count] = k;
                count++;
            }
        }
//        while(i*i<=n){
//            int temp = i;
//            while(temp<=n){
//                ans[temp] = true;
//                temp = temp*i;
//            }
//            j=i+1;
//            while(!ans[j]){
//                i++;
//            }
//            for(boolean bb:ans){
//                if(bb==false){
//                   // result[]=
//                }
//
//            }
//        }
        return result;
    }
    public int sumOfDigits(int n) {
        // code here
        int count=0;
        while(n>0){
            int r = n%10;
            count+=r;
            n = n/10;

        }
        return count;
    }
    public int getSecondLargest(int[] arr) {
        // code here
        int max=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                smax= max;
                max=arr[i];
            }
            else if(arr[i]>smax && arr[i]!=max){
                smax = arr[i];
            }
        }
        if(smax==Integer.MIN_VALUE){
            return -1;
        }
        return smax;

    }
    void pushZerosToEnd(int[] arr) {
        // code here
       /* int left=0, right=arr.length;
        while(left<right){
            while(arr[left]!=0){
                left++;
            }
            while(arr[right]!=0){
                right--;
            }
            if(arr[left]==arr[right]){
                int temp=arr[left];
                arr[left]=arr[right];
                arr[right]=temp;
            }
        }*/
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[count];
                arr[count]=temp;
                count++;
            }

        }
    }
    public void primeCount(int n){

        /*       int i=0;
        while(i*i<=n) {
            if(i*i==n){
                return true;
            }
            i++;
        }
        return false;*/
    }
    public static void main(String arg[]){
        //System.out.println(new isPrime().isPrime(36));
        int arr[]={1, 2, 0, 4, 3, 0, 5, 0};
        //System.out.println(new isPrime().getSecondLargest(arr));
        //new isPrime().pushZerosToEnd(arr);
        int res[]= new isPrime().sieve(10);
    }
}
