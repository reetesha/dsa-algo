package com.leetcode.medium;

import java.util.HashSet;

public class Arrays {
    public boolean isValidSudoku(char[][] board) {

        HashSet<Character> rowSet[]= new HashSet[9];
        HashSet<Character> columnSet[]= new HashSet[9];
        HashSet<Character> boxSet[]= new HashSet[9];

        for(int i=0;i<9;i++){
            rowSet[i]= new HashSet<>();
            columnSet[i]= new HashSet<>();
            boxSet[i]= new HashSet<>();

        }
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){

                if(board[i][j]!='.'){

                    if(rowSet[i].contains(board[i][j])){
                        return false;
                    }
                    rowSet[i].add(board[i][j]);

                    if(columnSet[j].contains(board[i][j])){
                        return false;
                    }
                    columnSet[j].add(board[i][j]);

                    int boxIndex=3*(i/3) + (j/3);
                    if(boxSet[boxIndex].contains(board[i][j])){
                        return false;
                    }
                    boxSet[boxIndex].add(board[i][j]);
                }
            }
        }
        return true;
    }

    public static void main(String arg[]) {
        char[][] board = {
                {'5','3','.','.','7','.','.','.','.'},
                {'6','.','.','1','9','5','.','.','.'},
                {'.','9','8','.','.','.','.','6','.'},
                {'8','.','.','.','6','.','.','.','3'},
                {'4','.','.','8','.','3','.','.','1'},
                {'7','.','.','.','2','.','.','.','6'},
                {'.','6','.','.','.', '.','2', '8', '.'},
                {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
                {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
                };
        System.out.println(new Arrays().isValidSudoku(board));

        /*        int[][] board = {
                {5, 3, 0, 0, 7, 0, 0, 0, 0},
                {6, 0, 0, 1, 9, 5, 0, 0, 0},
                {0, 9, 8, 0, 0, 0, 0, 6, 0},
                {8, 0, 0, 0, 6, 0, 0, 0, 3},
                {4, 0, 0, 8, 0, 3, 0, 0, 1},
                {7, 0, 0, 0, 2, 0, 0, 0, 6},
                {0, 6, 0, 0, 0, 0, 2, 8, 0},
                {0, 0, 0, 4, 1, 9, 0, 0, 5},
                {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };*/
    }

}