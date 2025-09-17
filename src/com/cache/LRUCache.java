package com.cache;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class LRUCache {

    int capacity;
    HashMap<Integer,ListNode> map = new HashMap<>();
    public LRUCache(int capacity) {
        this.capacity= capacity;
    }

    /*public int get(int key) {
    }*/

    public void put(int key, int value) {
        ListNode node = new ListNode(key,value);
        //add(node);
        map.put(key,node);

    }
    /*public void add(ListNode node){
        ListNode previousNode =

    }

    public void remove(ListNode node){

    }
*/

    public static void main(String arg[]){
        LRUCache lRUCache = new LRUCache(2);
        lRUCache.put(1, 1); // cache is {1=1}
        lRUCache.put(2, 2); // cache is {1=1, 2=2}
        /*System.out.println(lRUCache.get(1));    // return 1
        lRUCache.put(3, 3); // LRU key was 2, evicts key 2, cache is {1=1, 3=3}
        System.out.println(lRUCache.get(2));    // returns -1 (not found)
        lRUCache.put(4, 4); // LRU key was 1, evicts key 1, cache is {4=4, 3=3}
        System.out.println(lRUCache.get(1));    // return -1 (not found)
        System.out.println(lRUCache.get(3));    // return 3
        System.out.println(lRUCache.get(4));    // return 4*/
    }

    class ListNode{
        int key;
        int value;
        ListNode head;
        ListNode tail;
        ListNode(int key, int value){
            this.key= key;
            this.value= value;
            this.head=new ListNode(-1,-1);
            this.tail=new ListNode(-1,-1);
        }
    }
}