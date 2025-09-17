package com.prep;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class QueueTest {

    public static void main(String arg[]) {
        QueueTest queueTest = new QueueTest();
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        queueTest.pushAndPopFromQueue(list);

    }
    private static void pushAndPopFromQueue(List<Integer> nums) {
        Queue<Integer> queue = new LinkedList<>();
        for(int num : nums){
            queue.add(num);
        }

        while(!queue.isEmpty()){
            System.out.println(queue.poll());
        }
    }
}

