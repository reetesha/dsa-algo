package com.leetcode;
import java.util.HashMap;
import java.util.LinkedList;

public class MyHashMap {
    int capacity=1000;
    LinkedList<Entry>[] map;

    public MyHashMap() {
        this.map=new LinkedList[capacity];
    }

    public void put(int key, int value) {
        int bucket = key%capacity;
        if(map[bucket]==null){
            map[bucket]=new LinkedList<>();
            map[bucket].add(new Entry(key,value));
        }
        else{
            for(Entry entry:map[bucket]){
                if(entry.key==key){
                    entry.value=value;
                    return;
                }
            }
            map[bucket].add(new Entry(key,value));
        }
    }

    public int get(int key) {
        int bucket = key%capacity;
        if(map[bucket]==null) return -1;
        for(Entry entry: map[bucket]){
            if(entry.key==key){
                return entry.value;
            }
        }
        return -1;

    }

    public void remove(int key) {
        int bucket= key%capacity;
        Entry temp=null;
        if(map[bucket]==null) {
            return;
        }
        else {
            for(Entry entry:map[bucket]){
                if(entry.key==key){
                    temp = entry;
                }
            }
            if(temp==null) return;
            map[bucket].remove(temp);
        }
    }

    public static void main(StringAlgo arg[]){
        MyHashMap myMap = new MyHashMap();
        //add [94,5]
        //get 94
        //get 94


        myMap.put(94, 5); // The map is now [[1,1]]
        System.out.println(myMap.get(94));    // return 1, The map is now [[1,1], [2,2]]
        System.out.println(myMap.get(94));    // return 1, The map is now [[1,1], [2,2]]

        myMap.remove(94);

        myMap.put(94, 74); // The map is now [[1,1]]
        System.out.println(myMap.get(94));    // return 1, The map is now [[1,1], [2,2]]
        //myMap.put(2, 2); // The map is now [[1,1], [2,2]]
        /*myMap.remove(1);
        System.out.println(myMap.get(1));    // return 1, The map is now [[1,1], [2,2]]
        System.out.println(myMap.get(3));    // return -1 (i.e., not found), The map is now [[1,1], [2,2]]
        myMap.put(2, 1); // The map is now [[1,1], [2,1]] (i.e., update the existing value)
        System.out.println(myMap.get(2));    // return 1, The map is now [[1,1], [2,1]]
        myMap.remove(2); // remove the mapping for 2, The map is now [[1,1]]
        System.out.println(myMap.get(2));    // return -1 (i.e., not found), The map is now [[1,1]]*/

        /*
        ["MyHashMap","get","put","put","put","remove","put","put","put","get","put","put","put","put","get","put","get","put","put","put","put","remove","put","put","put","put","put","put","put","get","put","put","put","put","put","put","put","put","put","put","put","put","put","remove","put","remove","put","remove","put","remove","put","put","put","remove","put","put","put","put","get","put","put","put","get","remove","put","put","put","put","remove","put","put","put","get","put","put","get","get","put","put","put","put","put","put","put","put","get","put","put","put","get","get","remove","remove","put","get","get","put","get","put","put","get"]
         */


    }
}

class Entry{
    int key;
    int value;
    public Entry(int key, int value) {
        this.key = key;
        this.value = value;
    }
}