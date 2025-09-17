package com.leetcode;

public class BitManipulations {
/*    public int reverseBits(int n) {

    }*/

    public int getSum(int a, int b) {
        while (b != 0) {
            int temp = (a & b)<<1;
            a= a^b ;
            b= temp;
        }
    return a;
    }

    public int hammingWeight(int n) {
        int sum = 0;
        while (n != 0) {
            sum++;
            n &= (n-1);
        }
        return sum;
    }
    public int missingNumber(int[] nums) {
        int missing = nums.length;
        for (int i = 0; i < nums.length; i++) {
            missing +=(i-nums[i]);
        }
        return missing;
    }
    public int reverseBits(int n) {
        int result=0;
        for(int i= 0; i < 32;i++){
            int lsb= n & 1;
            int revereLsb= lsb << (31-i);
            result ^= revereLsb;
            n>>=1;
        }
        return result;
    }
    public int[] countBits(int n) {
        int arr[] =new int[n+1];
        for(int i=0;i<=n;i++){
            arr[i] = countSetBit(i);

        }
        return arr;
    }
    public int countSetBit(int n) {
        int countSetBit=0;
        while(n!=0){
            if ( (n& 1) ==1)
                countSetBit++;
            n>>=1;
        }
        return countSetBit;
    }

    public int singleNumber(int[] nums) {
        int result=0;
        for(int i=0;i<nums.length;i++){
            result ^= nums[i];
        }
        return result;
    }
    public static void main(StringAlgo[] args) {
        //int nums[]={3,0,1};
        //System.out.println(new BitManipulations().missingNumber(nums ));
        //System.out.println(new BitManipulations().reverseBits(43261596 ));
        int[] nums = {4,1,2,1,2};//{2,2,1};
        System.out.println(new BitManipulations().singleNumber(nums ));


    /*    BitManipulations bitManipulations = new BitManipulations();
        int arr[]= bitManipulations.countBits(5);
        for(Integer i:arr){
            System.out.print(i+" ");

        }*/
    }
}
