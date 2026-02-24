package com.gourav;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

public class RandomizedSet {

    HashSet<Integer> set;
    List<Integer> list;
    Random rand;
    public RandomizedSet() {
         this.set = new HashSet<>();
         this.list= new ArrayList<>();
         this.rand= new Random();
    }

    public boolean insert(int val) {
        if(set.contains(val)) {
            return false;
        }else{
            set.add(val);
            list.add(val);
            return true;
        }

    }

    public boolean remove(int val) {
        if(set.contains(val)) {
            set.remove(val);
            list.remove(val);
            return true;
        }else{
            return false;
        }
    }

    public int getRandom() {
        if(list.size()>0) {
            Integer anyIndex = rand.nextInt(list.size()-1);
            return list.get(anyIndex);
        }else{

            return -1;
        }
    }

    public static void main(String arg[]){
        RandomizedSet randomizedSet = new RandomizedSet();
        randomizedSet.insert(1); // Inserts 1 to the set. Returns true as 1 was inserted successfully.
        randomizedSet.insert(10);
        randomizedSet.insert(20);
        randomizedSet.insert(30);
        randomizedSet.getRandom();
        randomizedSet.getRandom();
        /*randomizedSet.remove(2); // Returns false as 2 does not exist in the set.
        randomizedSet.insert(2); // Inserts 2 to the set, returns true. Set now contains [1,2].
        randomizedSet.getRandom(); // getRandom() should return either 1 or 2 randomly.
        randomizedSet.remove(1); // Removes 1 from the set, returns true. Set now contains [2].
        randomizedSet.insert(2); // 2 was already in the set, so return false.
        randomizedSet.getRandom(); // Since 2 is the only number in the set, getRandom() will always return 2.*/
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */
