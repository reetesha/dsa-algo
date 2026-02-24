package com.graph;

import java.util.List;

public class KeysAndRooms {

    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n=rooms.size();
        boolean visited[]= new boolean[n];
        dfs(0, rooms, visited);

        for(int j=0;j<rooms.size();j++){
            if(!visited[j]){
                return false;
            }
        }
        return true;
    }

    void dfs(int currentRoom,List<List<Integer>> rooms, boolean [] visited ){

        visited[currentRoom]= true;

        for(int i=0;i<rooms.get(currentRoom).size();i++){
            int key= rooms.get(currentRoom).get(i);
            if(!visited[key]){
                dfs(key, rooms, visited);
            }
        }
    }
}
