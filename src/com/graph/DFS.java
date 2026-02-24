package com.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;

public class DFS {

    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Integer> stk= new Stack<Integer>();
        int n = adj.size();
        boolean visited[] = new boolean[n];

        for(ArrayList<Integer> list:adj) {
            Collections.sort(list);
        }
        stk.push(0);
        visited[0] = true;

        while(!stk.isEmpty()){
            int node = stk.pop();
            ans.add(node);
            ArrayList<Integer> neighbors = adj.get(node);
            for(int i=neighbors.size()-1;i>-0;i--){
                int neigh= neighbors.get(i);
                if(visited[neigh]==false){
                    visited[neigh] = true;
                    stk.push(neigh);
                }

            }

        }
        return ans;
    }
    public ArrayList<Integer> dfsRec(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = adj.size();
        boolean visited[] = new boolean[n];
        helper(0,visited, adj, ans);
        return ans;
    }

    public void helper(int source, boolean []visited, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> ans) {

        visited[source] = true;
        ans.add(source);

        for(int neigh:adj.get(source)){
            if(!visited[neigh]){
                helper(neigh, visited, adj, ans);
            }
        }
    }
    public static void main(String arg[]){

    }
}
