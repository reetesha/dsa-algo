package com.graph;

import com.stack.RemoveAllOccurrences;

import java.util.*;

public class Graphs {

    public static void main(String arg[]){
        Graph g= new Graph(4);
        g.addEdge(0,1);
        g.addEdge(0,3);
        g.addEdge(1,2);
        g.addEdge(3,2);

        g.addVertex();
        g.addEdge(2,4);


        /*AdjancyListGraph g1= new AdjancyListGraph(4);
        g1.addVertex(1);
        g1.addVertex(2);
        g1.addVertex(3);
        g1.addVertex(4);

        g1.addEdge(0,1);
        g1.addEdge(1,2);
        g1.addEdge(3,2);
        g1.addEdge(0,2);
        g1.removeEdge(2,0);*/
    }
}
class Graph{

    private int numVertices;
    private int adjMatrix [][];

    public Graph(int numVertices){
        this.numVertices= numVertices;
        adjMatrix= new int [numVertices][numVertices];
    }

    void addEdge(int i, int j){
        adjMatrix[i][j] =1;
        adjMatrix[j][i] =1;
    }
    void removEdge(int i, int j){
        adjMatrix[i][j] =0;
        adjMatrix[j][i] =0;
    }

    void addVertex(){
        int [][] newAdjMatrix = new int[numVertices+1][numVertices+1];
        for(int i=0;i<adjMatrix.length;i++){
            for(int j=0;j<adjMatrix[0].length;j++){
                newAdjMatrix[i][j] = adjMatrix[i][j];
            }
            newAdjMatrix = adjMatrix;
            numVertices++;
        }
    }

    void removVertex(){
        int [][] newAdjMatrix = new int[numVertices-1][numVertices-1];
        for(int i=0;i<adjMatrix.length;i++){
            for(int j=0;j<adjMatrix[0].length;j++){
                newAdjMatrix[i][j] = adjMatrix[i][j];
            }
            newAdjMatrix = adjMatrix;
            numVertices--;
        }
    }
}

class AdjancyListGraph{
    private Map<Integer, List<Integer>> adjancyList;

    public AdjancyListGraph(){
        this.adjancyList = new HashMap<>();
    }
    public void addVertex(int vertex){
        adjancyList.put(vertex, new LinkedList<Integer>());
    }
    public void addEdge(int source, int destination){
        adjancyList.get(source).add(destination);
        adjancyList.get(destination).add(source);
    }
    public void removeEdge(int source, int destination){
        adjancyList.get(source).remove((Integer) destination);
        adjancyList.get(destination).remove((Integer)source);
    }

    public void removeVertex(int vertex){
        adjancyList.remove(vertex);
        for(List<Integer> neighbors:adjancyList.values()){
            neighbors.remove((Integer) vertex);
        }
    }
}
