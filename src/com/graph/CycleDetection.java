package com.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CycleDetection {

    public boolean isCycle(int V, int[][] edges) {
        // Code here
        Map<Integer, List<Integer>> adjList = new HashMap<>();
        for (int i = 0; i < V; i++) {
            adjList.put(i, new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adjList.get(u).add(v);
            adjList.get(v).add(u); // For undirected graph
        }
        boolean[] visited = new boolean[V];

        // Iterate through all vertices to handle disconnected components
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (dfs(i, -1, adjList, visited)) {
                    return true;
                }
            }
        }
        return false;
    }
    boolean dfs(int source, int parent, Map<Integer, List<Integer>> adjList, boolean []visited) {
        visited[source] = true; // Mark the current node as visited

        // Recur for all the vertices adjacent to this vertex
        for (int neighbor : adjList.get(source)) {
            // If the neighbor is not visited, then recurse for that adjacent node
            if (!visited[neighbor]) {
                if (dfs(neighbor, source, adjList, visited)) {
                    return true;
                }
            }
            // If an adjacent vertex is visited and is not the parent of the current vertex,
            // then there exists a cycle in the graph.
            else if (neighbor != parent) {
                return true;
            }
        }
        return false; // No cycle found from this path
    }

}