package com.savyint;

/*
        1 2 10 14
        3 5 11 18
        7 9 21 22
        12 15 24 30

Implement a search algorithm to search for presence or absence of a value.
*/

import java.util.ArrayList;
import java.util.List;

public class Matrix {

    //Leetcode and sorted by left to right and top to buttom
    public boolean searchMatrixII(int[][] matrix, int target) {
        int r=matrix.length-1,c=0;
        while(r>=0 && c<matrix[r].length){
            if(matrix[r][c]==target){
                return true;
            }
            else if(matrix[r][c]<target){
                c=c+1;
            }
            else if(matrix[r][c]>target){
                r=r-1;
            }
        }
        return false;
    }

    //Leetcode 74 search 2D Matrix
    public boolean searchMatrix(int[][] matrix, int target) {
        int rowIndex=potentialRowSearch(matrix, target);
        if(rowIndex!=-1) return binarySearchOverRow(rowIndex,matrix, target);
        else return false;

    }

    public int potentialRowSearch(int[][] matrix, int target){
        int top=0,bottom=matrix.length-1;
        while(top<=bottom){
            int mid= (top+bottom)/2;

            if(target>=matrix[mid][0] && target<=matrix[mid][matrix.length-1]){
                return mid;
            }
            else if(target>matrix[mid][0]){
                top=mid+1;
            }
            else if(target<matrix[mid][0]){
                bottom=mid-1;
            }
        }
        return -1;
    }

    public boolean binarySearchOverRow(int rowIndex,int[][] matrix, int target){
        int left=0,right=matrix[rowIndex].length-1;
        while(left<=right){
            int mid= (left+right)/2;

            if(target==matrix[rowIndex][mid]){
                return true;
            }
            else if(target>matrix[rowIndex][0]){
                left=mid+1;
            }
            else if(target<matrix[mid][0]){
                right=mid-1;
            }
        }
        return false;
    }

    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result=new ArrayList<>();
        int colBegin=0, colEnd=matrix[0].length-1;
        int rowBegin=0, rowEnd=matrix.length-1;

        int rowIndex=0, colIndex=-1, index=-1;

        while(colBegin<=colEnd && rowBegin<=rowEnd) {

            //1. Traverse Right ( Left----> right)
            for(int i=colBegin;i<=colEnd;i++){
                result.add(matrix[rowBegin][i]);
            }
            rowBegin++;

            //2.Traverse Bottom( top---> Bottom)
            for(int i=rowBegin;i<=rowEnd;i++){
                result.add(matrix[i][colEnd]);
            }
            colEnd--;

            //3. Traverse left ( Right---> Left)
            if(rowBegin<=rowEnd)
            for(int i=colEnd;i>=colBegin;i--){
                result.add(matrix[rowEnd][i]);
            }
            rowEnd--;

            //4. Traverse Up ( buttom---> top)
            if(colBegin<=colEnd)
            for(int i=rowEnd;i>=rowBegin;i--){
                result.add(matrix[i][colBegin]);
            }
            colBegin++;
        }
        return result;
    }
    public static void main(String arg[]){
        Matrix arr = new Matrix();
       /*int nums[][]={{1,2,3},
                      {4,5,6},
                      {7,8,9}};*/
       /* int nums[][]={{1, 2, 3, 4},
                      {5, 6, 7, 8},
                      {9,10,11,12}};*/
       //int nums[][]={{6,9,7}};
        //int nums[][]={{6}, {9}, {7}};

        int nums[][]= {{1,2},
                       {3,4}};


        List<Integer> res=arr.spiralOrder(nums);
        for(int ele:res){
            System.out.println(ele);
        }
        /*int nums[][]={{1,3,5,7},
                {10,11,16,20},
                {23,30,34,60}};
        int target = 3;*/
    /*int [][] nums = //{{-1,3}};
                   {{1,4,7,11,15},
                    {2,5,8,12,19},
                    {3,6,9,16,22},
                    {10,13,14,17,24},
                    {18,21,23,26,30}};
*/

        /*{{1,2,10,14},
                     {3, 5,11,18},
                     {7, 9, 21,22},
                    {12,15, 24,30}
                    };*/


        //System.out.println(arr.searchMatrix(nums, 3));

    }

    //map(7,row[i] )/ {7, 9, 21,22},
    //map(12,row[i] )/ {12,15, 24,30}




}
