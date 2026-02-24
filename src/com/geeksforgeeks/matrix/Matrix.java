package com.geeksforgeeks.matrix;

import java.util.ArrayList;

public class Matrix {
    private static void transpose(int[][] matrix) {
        //transpose of a matrix
        /*int [][] transpose =  new int [matrix[0].length][matrix.length];
        for(int i = 0; i< matrix.length; i++){
            for(int j = 0; j< matrix[0].length; j++){
                transpose[j][i]= matrix[i][j];
            }
        }*/
        int l=0,r=matrix.length-1;

        while(l<r){
            for(int i=0;i<(r-l);i++){
                int top=l,bottom=r;
                //swap 4 varable

                //1. Move topLeft to temp variable
                int topLeft = matrix[top][l+i];

                //2. move bottomLeft to topLeft
                matrix[top][l+i] = matrix[bottom-i][l];

                //3. move bottomright to bottomleft
                matrix[bottom-i][l] = matrix[bottom][r-i];

                //4. move bottomLeft to topLeft
                matrix[bottom][r-i] = matrix[top+i][r];

                //4. move temp to topright
                matrix[top+i][r] = topLeft;
            }
            l++;r--;
        }


        System.out.println();
    }
    public static void main(String arg[]){
        int [][] matrix = {{1,2,3},{4,5,6},{7,8,9}};

        transpose(matrix);

        //Rotate matrix by 90%
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                matrix[j][i]=matrix[i][j];
            }
        }
        System.out.println();

        int [][] a = {{1,2,3},{4,5,6},{7,8,9}};
        //row major
        for(int i=0;i<a.length;i++) {
            for (int j = 0; j < a[0].length; j++) {
                System.out.print(a[i][j]);
            }
            System.out.println();
        }
        //column major
        for(int i=0;i<a[0].length;i++) {
            for (int j = 0; j < a.length; j++) {
                System.out.print(a[j][i]);
            }
            System.out.println();
        }

        int [][] mat = {{1,2,3},{4,5,6},{7,8,9}};

        //Upper Traigle
        ArrayList<Integer> list = new ArrayList<Integer>();
        int area=0;
        for(int i=0;i<mat.length;i++){
            for(int j=i;j<mat[0].length;j++){
                area+=mat[i][j];
            }
        }
        list.add(area);

        int area2=0;
        System.out.println();
        for(int r=0;r<a[0].length;r++) {
            for (int c = 0; c <=r; c++) {
                area2+=a[r][c];
            }
        }
        list.add(area2);




        //int [][] mat = {{1,2,5,6},{3,5,12,1},{4,10,4,3},{5,6,2,3}};

/*        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[0].length;j++){
                System.out.print(a[i][j]);
            }
            System.out.println();
        }*/

/*        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[0].length;j++){
                System.out.print(a[j][i]);
            }
            System.out.println();
        }*/

    }


}
