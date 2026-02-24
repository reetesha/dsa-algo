package com.wayfair;

import java.io.*;
import java.util.*;

import static java.util.stream.Collectors.joining;

public class Solution {
    public static String SuspiciousActivity() {
        List<List<Object>> records = new ArrayList<List<Object>>();
        records.add(Arrays.asList("Paul", 1100));
        records.add(Arrays.asList("Paul", 1355));
        records.add(Arrays.asList("Jennifer", 1910));
        records.add(Arrays.asList("John", 830));
        records.add(Arrays.asList("Paul", 1315));
        records.add(Arrays.asList("John", 835));
        records.add(Arrays.asList("Paul", 1405));
        records.add(Arrays.asList("Paul", 1630));
        records.add(Arrays.asList("John", 855));
        records.add(Arrays.asList("John", 930));
        records.add(Arrays.asList("John", 915));
        records.add(Arrays.asList("Jennifer", 1335));
        records.add(Arrays.asList("Jennifer", 730));
        records.add(Arrays.asList("John", 1630));

        // Write your code here
        //key = name , value = all start time
        //rite to logic to find 1 hour window
        //1 hour window - 3 digit, and 4 digit,
        HashMap<String, List<Integer>> map = new HashMap<>();
        HashMap<String, Integer> mapCounter = new HashMap<>();
        HashMap<String, List<Integer>> ans = new HashMap<>();


        for(List record: records){
            List<Object> ob= record;
            String name = ob.get(0).toString();
            int StartTime = Integer.parseInt(ob.get(1).toString());

            if(map.containsKey(name)){

                List<Integer> time = map.get(name);
                for(Integer lastTime:time){
                    if((StartTime-lastTime)<100){
                        //Flag It
                        if(mapCounter.get(name)==null){
                            mapCounter.put(name,1);
                        } else{
                            mapCounter.put(name,mapCounter.get(name)+1);
                        }
                    }
                }
                time.add(StartTime);
                map.put(name,time);
                if(mapCounter.get(name) !=null && mapCounter.get(name)>=3){
                    ans.put(name,map.get(name));
                }


            }else{
                List<Integer> timeList= new ArrayList<>();
                timeList.add(StartTime);
                map.put(name,timeList);
            }

        }
        return ans.toString();
    }
    public static void main(String[] args) throws IOException {
        System.out.println(new Solution().SuspiciousActivity());
        //BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        //String result = Result.SuspiciousActivity();

        //bufferedWriter.write(result);
        //bufferedWriter.newLine();

        //bufferedWriter.close();
    }
}
