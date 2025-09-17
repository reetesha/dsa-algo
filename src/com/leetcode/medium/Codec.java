package com.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

public class Codec {

    // Encodes a list of strings to a single string.
    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();

        for(String str:strs){
            result.append(str.length()+"#"+str);
        }
        return result.toString();
    }

    // Decodes a single string to a list of strings.
    public List<String> decode(String s) {
        List<String> decodeStrings = new ArrayList<>();
        int i=0;
        while(s.length()>0 && i<s.length()){
            StringBuilder stgBuilder = new StringBuilder();
            // 1. Find the delimter
            int delimeter = s.indexOf("#",i);

            //2. Get the length, which is before delimter
            int length = Integer.parseInt(s.substring(i,delimeter));

            //3. get the string, which is of 'length' length after the delimeter
            String subString = s.substring(delimeter+1,delimeter+1+length);

            //4. Add the substring to the list
            decodeStrings.add(subString);

            i= delimeter+1+length;

        }
        return decodeStrings;
    }
    //            int count=0;
//            if(s.charAt(i)=='#'){
//                count=Character.getNumericValue(s.charAt(i-1));
//                if(count==0){
//                    result.add("");
//                }
//            }
//            while(count>0){
//                stgBuilder.append(s.charAt(++i));count--;
//            }
//            if(!stgBuilder.isEmpty()){
//                result.add(stgBuilder.toString());
//            }


    public static void main(String arg[]){
        List<String> dummy_input = new ArrayList<>();
        //dummy_input.add("");
        //dummy_input.add("");
        dummy_input.add("63/Rc");
        dummy_input.add("h");
        dummy_input.add("BmI3FS~J9#vmk");
        dummy_input.add("7uBZ?7*/");
        dummy_input.add("24h+X");
        dummy_input.add("O ");
        //dummy_input.add("Hello");
        //dummy_input.add("World");
        String s = new Codec().encode(dummy_input);
        System.out.println(s);
        List<String> result = new Codec().decode(s);
        for(String str:result){
            System.out.println(str);
        }
    }
}
