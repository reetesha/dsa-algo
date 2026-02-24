package com.gourav;

import java.util.*;

public class StringLexiography {

    class SortString{
        public Integer getFreq() {
            return freq;
        }

        public void setFreq(Integer freq) {
            this.freq = freq;
        }

        public Character getCh() {
            return ch;
        }

        public void setCh(Character ch) {
            this.ch = ch;
        }

        Integer freq;
        Character ch;

        SortString(Character ch, Integer freq){
            this.freq= freq;
            this.ch= ch;
        }
    }
    public String frequencySort(String s) {

        HashMap<Character, Integer> freq= new HashMap<>();

        //1. create frequence chart
        for(int i=0;i<s.length();i++){
            if(freq.containsKey(s.charAt(i))){
                int count = freq.get(s.charAt(i))+1;
                freq.put(s.charAt(i), count);
            }else{
                freq.put(s.charAt(i), 1);
            }
        }

        //2. sort in decreasing order
        List<SortString> sortString = new ArrayList<>();
        for(Map.Entry<Character, Integer> entry:freq.entrySet()){
            sortString.add(new SortString(entry.getKey(),entry.getValue()));
        }
        sortString.sort(Comparator.comparingInt((SortString st) -> st.freq).reversed());

        StringBuilder res=new StringBuilder();

        for(SortString str:sortString){
            int freuence= str.getFreq();
            while(freuence!=0){
                res.append(str.getCh());
                freuence--;
            }

        }
        return res.toString();

    }
    class SortPeople{
        public SortPeople(String names, int height) {
            this.names = names;
            this.height = height;
        }

        public String getNames() {
            return names;
        }

        public void setNames(String names) {
            this.names = names;
        }

        public int getHeight() {
            return height;
        }

        public void setHeight(int height) {
            this.height = height;
        }

        String names;
        int height;

    }

    public String[] sortPeople(String[] names, int[] heights) {
        int n= names.length;
        SortPeople sortPeople[]=new SortPeople[n];
        for(int i=0;i<n;i++){
            sortPeople[i]=new SortPeople(names[i],heights[i]);
        }
        Arrays.sort(sortPeople,(a,b)->b.height-a.height);
        String[] result= new String[n];
        for(int i=0;i<sortPeople.length;i++){
            result[i] = sortPeople[i].getNames();
        }
        return result;

    }
    public static void main(String arg[]){
        String s = "tree";
        //new StringLexiography().frequencySort(s);

        String names[] = {"Mary","John","Emma"};
        int heights[] = {180,165,170};
        new StringLexiography().sortPeople(names, heights);
    }
}
