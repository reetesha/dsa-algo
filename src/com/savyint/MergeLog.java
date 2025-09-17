package com.savyint;

import java.util.LinkedList;
import java.util.List;

/*
Problem:
Merge N lists of logs from different sources. Each log has a timestamp.Return a single list of logs sorted by time, removing pure duplicates.
L1 --> "abc: 1", "def: 3:00", "agag:9", "abc:2"
Return -->  "abc: 1",def: 3:00","agag:9"

*/


import java.sql.Array;
import java.util.LinkedList;
import java.util.List;

public class MergeLog {

  /*  public List<String>[] mergeList(List<String>[] lists){
        List<String>[] result;

        for(List<String> list: lists){
            for(String s:list) {
                //Parse to fetch the log data and Timestamp
                //String logData = s.substring(":");
                //String timeStamp = s. ("");
                //list--Timestamp
                //Get list with the timestamp

                //Swap the list

                //Sort(list)--> List of sorted by Timestamp

                //construct the new List and add all the list element into the Result

            }
        }

        return result;
    }*/


    public static void main(String arg[]){
        List<String> list = new LinkedList<>();
        list.add("abc");

    }
}
