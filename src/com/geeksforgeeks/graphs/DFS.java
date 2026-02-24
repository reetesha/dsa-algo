package com.geeksforgeeks.graphs;

import java.util.*;

public class DFS {

    public List<List<Integer>> printGraph(int V, int edges[][]) {

        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        // Fill adjacency list from edges
        for(int i=0;i<edges.length;i++){
            int u= edges[i][i];
            int v= edges[i][i];
            // For undirected graph
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        return adj;
    }

    static public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {

        // code here
        int n= adj.size();
        ArrayList<Integer> res = new ArrayList<>();
        Boolean[] visited= new Boolean[n];
        Stack<Integer> stk = new Stack<Integer>();
        int source =adj.get(0).get(0);
        stk.push(source);
        while(!stk.isEmpty()){
            int node= stk.pop();
            if(visited[node]==true){
                continue;
            }
            visited[node]=true;
            res.add(node);
            int size=adj.get(node).size();
            for(int i=size-1;i>=0;i--){
                int v= adj.get(node).get(i);
                if(!visited[node]){
                    stk.push(v);
                }
            }
        }
        return res;

    }
    void dfsRec(int source, boolean visited[],ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> ans){

        visited[source]= true;
        ans.add(source);
        // Get the neighbors of the current source node
        for (int neigh : adj.get(source)) {
            // Recursively call DFS for unvisited neighbors
            if (!visited[neigh]) { // <-- Corrected condition: check if the neighbor is visited
                dfsRec(neigh, visited, adj, ans);
            }
        }
    }

    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n= adj.size();
        ArrayList<Integer> res = new ArrayList<>();
        Boolean[] visited= new Boolean[n];
        int source =adj.get(0).get(0);
        Queue<Integer> q=new LinkedList<>();
        q.add(source);
        while(!q.isEmpty()){
            int curr= q.poll();
            res.add(curr);
            // visit all the unvisited
            // neighbours of current node
            for(int x: adj.get(curr)){
                if(!visited[x]){
                    visited[x] = true;
                    q.add(x);
                }
            }
        }
        return res;


    }

    static void addEdge(ArrayList<ArrayList<Integer>> adj, int s, int t){
        // Add edge from vertex s to t
        adj.get(s).add(t);
    }
    public static void main(String arg[]){
        int V = 3, edges[][]= {{0, 1}, {1, 2},{2, 0}};
        //List<List<Integer>> printGraph = new DFS().printGraph(V,edges);

        // Create an adjacency list for the graph
        ArrayList<ArrayList<Integer> > adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Populate the adjacency list with edges
        for (int[] e : edges) {
            addEdge(adj, e[0], e[1]);
        }
        System.out.println("Complete DFS of the graph:");
        dfs(adj);


    }
}
