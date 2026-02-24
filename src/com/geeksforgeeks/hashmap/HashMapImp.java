package com.geeksforgeeks.hashmap;

import java.util.ArrayList;
import java.util.LinkedList;

public class HashMapImp {
    int capacity=1000;
    LinkedList<Entry>[] map;

    HashMapImp(){
        this.map= new LinkedList[capacity];
    }
    public static void main(String arg[]){

    }
}

class Entry{
    int key;
    int value;
    Entry(int key,int value){
        this.key= key;
        this.value= value;
    }
}
