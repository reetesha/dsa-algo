package com.geeksforgeeks.backtracking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BacktrackingDS {
    // Directions: Down, Left, Right, Up
    static String dir = "DLRU";
    static int[] dr = {1, 0, 0, -1};
    static int[] dc = {0, -1, 1, 0};

    // Check if a cell is valid (inside the maze and open)
    boolean isValid(int r, int c, int n, int[][] maze) {
        return r >= 0 && c >= 0 && r < n && c < n && maze[r][c] == 1;
    }

    public ArrayList<String> ratInMaze(int[][] maze) {

        // code here
        ArrayList<String> ans = new ArrayList<>();
        int n = maze.length;
        StringBuilder path = new StringBuilder();


        if(maze[0][0]==1 && maze[n-1][n-1]==1){
            //Start from (0,0)
            possible_paths(0, 0, maze, path, ans);
        }
        // Sort results lexicographically
        Collections.sort(ans);

        return ans;
    }

    public void possible_paths(int i, int j, int[][] mat, StringBuilder path, ArrayList<String> ans) {
        int n = mat.length;
        //if destination is reached store the path
        if (i == n - 1 && j == n) {
            ans.add(path.toString());
            return;
        }

        //Mark current cell as visited
        mat[i][j] = 0;

        for (int d = 0; d < 4; d++) {
            int newi = i + dr[d], newj = j + dc[d];

            if (isValid(newi, newj, n, mat)) {
                path.append(dir.charAt(d));

                //Move to the next cell recursion
                possible_paths(newi, newj, mat, path, ans);

                //Backtracking
                path.deleteCharAt(path.length() - 1);
            }
        }
        //unmark current cell
        mat[i][j] = 1;
    }

    void permutation(String s){
        List<String> ans = new ArrayList<>();
        String path="";
        permute(s, path, ans);
        System.out.println(ans);
    }
    void permute(String s, String path, List<String> ans){
        if(s.length()==0){
            ans.add(path);
            return;
        }
        for(int i=0;i<s.length();i++){
            String newS= s.substring(0,i)+s.substring(i+1,s.length());
            String newPath= path+s.charAt(i);
            permute(newS, newPath, ans);
        }
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path= new ArrayList<>();
        permuteRec(nums, path, ans);
        System.out.println(ans);
        return ans;
    }
    void permuteRec(int[] nums, List<Integer> path,List<List<Integer>> ans){
        int n = nums.length;
        if(nums.length==0){
            ans.add(path);
            return;
        }
        for(int i=0;i<n;i++){
            int [] newS= {};//s.substring(0,i)+s.substring(i+1,s.length());
            List<Integer> newPath= new ArrayList<>();
            newPath.addAll(path);
            newPath.add(nums[i]);
            permuteRec(newS, newPath, ans);
        }
    }
       public static void main(String arg[]){
        int[][] maze = {
                {1, 0, 0, 0},
                {1, 1, 0, 1},
                {1, 1, 0, 0},
                {0, 1, 1, 1}
        };
        new BacktrackingDS().permutation("abc");

        ArrayList<String> result = new BacktrackingDS().ratInMaze(maze);

        for (String p : result) {
            System.out.print(p + " ");
        }
    }
}
