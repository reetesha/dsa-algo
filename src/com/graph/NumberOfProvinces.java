package com.graph;

import java.beans.Visibility;

public class NumberOfProvinces {

    public int findCircleNum(int[][] isConnected) {
        int n= isConnected.length;
        int count=0;
        boolean visited[] = new boolean[n];
        for(int i=0;i<isConnected.length;i++){
            if(!visited[i]){
                count++;
                dfs(i,isConnected, visited);
            }

        }
        return count;
    }

   void dfs(int i, int[][]isConnected, boolean []visited){
        visited[i]= true;
        for(int neigh=0;neigh<isConnected.length;neigh++){

            if(isConnected[i][neigh]==1 && !visited[neigh]){
                dfs(neigh, isConnected, visited);
            }
       }
    }
    public static void main(){
        //Input:
        int [][]isConnected = {{1,1,0},{1,1,0},{0,0,1}};
        //Output: 2
    }
}
