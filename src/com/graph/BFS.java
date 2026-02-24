package com.graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BFS {

    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n= adj.size();
        ArrayList<Integer> res = new ArrayList<>();
        boolean[] visited= new boolean[n];
        int source =0;
        Queue<Integer> q=new LinkedList<>();
        visited[source] = true;
        q.add(source);
        while(!q.isEmpty()){
            int curr= q.poll();
            res.add(curr);
            // visit all the unvisited
            // neighbours of current node
            for (int x : adj.get(curr)) {
                if (!visited[x]) {
                    visited[x] = true;
                    q.add(x);
                }
            }
        }
        return res;
    }
}
