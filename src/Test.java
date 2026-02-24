import java.util.HashMap;
import java.util.Map;

public class Test {
    public static void main(String arg[]){

        LRUCache lru1 = new LRUCache(1);
        lru1.put(2, 1); // cache is {1=1, 2=2}
        System.out.println(lru1.get(2));    // return 1

        LRUCache lru = new LRUCache(2);
        lru.put(1, 1); // cache is {1=1}
        lru.put(2, 2); // cache is {1=1, 2=2}
        System.out.println(lru.get(1));    // return 1
        lru.put(3, 3); // LRU key was 2, evicts key 2, cache is {1=1, 3=3}
        System.out.println(lru.get(2));    // returns -1 (not found)
        lru.put(4, 4); // LRU key was 1, evicts key 1, cache is {4=4, 3=3}
        System.out.println(lru.get(1));    // return -1 (not found)
        System.out.println(lru.get(3));    // return 3
        System.out.println(lru.get(4));    // return 4
    }
}

class LRUCache {
    int capacity;
    Node head, tail;
    Map<Integer, Node> map = new HashMap<>();
    public LRUCache(int capacity) {
        this.capacity= capacity;
        this.head = new Node(-1,-1);
        this.tail = new Node(-1,-1);
        this.head.next=tail;
        this.tail.prev=head;
    }

    public int get(int key) {
        Node node = map.get(key);

        if(node ==null) return -1;

        moveToFront(node);
        return node.val;

    }

    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node = map.get(key);
            node.val=value;
            moveToFront(node);
            map.put(key,node);
        }
        else if(map.size()==capacity){
            //remove from tail
            Node node= tail.prev;
            tail.prev.prev.next=tail;
            tail.prev=tail.prev.prev;
            map.remove(node.key);
        }

        Node newNode = new Node(key,value);
        addToFront(newNode);
        map.put(key,newNode);

    }


    void remove(Node node){
        node.next.prev=node.prev;
        node.prev.next=node.next;
    }

    void addToFront(Node node){
        node.next=head.next;
        node.prev=head;
        head.next.prev=node;
        head.next=node;
    }
    void moveToFront(Node node){
        remove(node);
        addToFront(node);
    }

}
class Node{
    int val, key;
    Node next,prev;
    Node(int key, int val){
        this.val=val;
        this.key=key;
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
