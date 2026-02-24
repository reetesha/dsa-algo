package com.geeksforgeeks.backtracking;

import java.util.ArrayList;

public class NQueen {

    // Recursive function to place queens
    void placeQueens(int row, int[][] mat, ArrayList<ArrayList<Integer>> result) {

    }

    // Function to find all solutions
    ArrayList<ArrayList<Integer>> nQueen(int n) {

        // Initialize the board
        int[][] mat = new int[n][n];
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        // Place queens
        placeQueens(0, mat, result);

        return result;
    }

    public static void main(String arg[]){
        int n = 4;
        ArrayList<ArrayList<Integer>> result = new NQueen().nQueen(n);
    }
}
