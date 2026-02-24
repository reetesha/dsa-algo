package com.graph;

import java.util.ArrayList;
import java.util.List;

public class Adjacency {

    //bi-directional
    List<List<Integer>> adjList (int V, int[][] edges){
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i=0;i<V;i++){
            adjList.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int u= edges[i][0];
            int v= edges[i][1];
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }
        return adjList;
    }

    public static void main (String argp[]){
        int V=8, edges[][]=new int[][]{{5,7},{0,1},{0, 4},{1, 2},{1, 3},{1, 4},{2, 3},{3, 4}};
                //{0,1}, {0,4}, {4,1}, {4,3}, {1,3}, {1,2}, {3,2}};
        new Adjacency().adjList(V, edges);
    }
}
