package com.oracle;

import java.util.ArrayList;
import java.util.List;

public class Calories {

    static long countPairs(List<Integer> items, int n){
        long count=0;

        int[] reminders=new int[60];
        for(int calories:items){
            int reminder=calories%60;
            int complement=(60-reminder)%60;
            count=count+reminders[complement];
            reminders[reminder]++;
        }

        return count;

    }

    public static void main(String args[]){

        List<Integer> items = new ArrayList<>();
        items.add(30);
        items.add(30);
        items.add(30);
        items.add(30);
        System.out.println(countPairs(items, 4));
    }
}
