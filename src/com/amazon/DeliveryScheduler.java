package com.amazon;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DeliveryScheduler {
    class Interval{
        int start,end, customerId;
        Interval(int start,int end, int customerId){
            this.start= start;
            this.end= end;
            this.customerId= customerId;
        }
    }

    class Visit{
        int visitTime;
        List<Integer> customers = new ArrayList<>();
        Visit(int visitTime){
            this.visitTime= visitTime;
        }
    }

    List<Visit> scheduleDeliveries(int[][] intervals){
        List<Interval> customers= new ArrayList<>();
        for(int i=0;i<intervals.length;i++){
            customers.add( new Interval(intervals[i][0], intervals[i][1], i));
        }
        //sort by end time - this take n ( log n) complexity
        Collections.sort(customers, (a,b)-> a.end-b.end);

        List<Visit> result = new ArrayList<>();

        int i=0;
        while(i<customers.size()){
            //Choose visit time as earliest end.
            int visitTime = customers.get(i).end;
            Visit visit= new Visit(visitTime);

            while(i<customers.size() && customers.get(i).start<=visitTime){
                visit.customers.add(customers.get(i).customerId);
                i++;
            }
            result.add(visit);

        }

        return result;
    }
    public static void main(String arg[]){
        int[][] input = {
                {1, 4},
                {2, 6},
                {4, 7},

                {6, 9},
                {8, 10}
        };
        List<Visit> plan = new DeliveryScheduler().scheduleDeliveries(input);
        for (Visit v : plan) {
            System.out.println("Visit at time " + v.visitTime + " -> Customers " + v.customers);
        }
    }
}
