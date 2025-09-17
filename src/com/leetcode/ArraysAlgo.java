package com.leetcode;

import java.sql.Array;
import java.util.*;

import static java.lang.Integer.parseInt;

public class ArraysAlgo {

    public int[] productExceptSelf(int[] nums) {
        int result[]=new int[nums.length];
        if(nums.length==0) return result;
        if(nums.length==1) return nums;

        int prefix=1, suffix=1;
        result[0] = 1;

        for(int i=1;i<nums.length;i++){
            //prefix = prefix*nums[i-1];
            result[i] = result[i-1]*nums[i-1];
        }

        result[nums.length-1]=result[nums.length-1]*suffix;
        for(int j=nums.length-1;j>=0;j--){
            result[j]=result[j]*suffix;
            suffix=suffix*nums[j];
        }

        return result;
    }
    public int maxProduct(int[] nums) {
        if(nums.length==0) return 0;
        if(nums.length==1) return nums[0];

        int prefix=1, suffix=1, maxProduct=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            if(prefix==0) {
                prefix=1;
            }
            if(suffix==0) {
                suffix=1;
            }

            prefix = prefix * nums[i];
            suffix = suffix * nums[nums.length - 1 - i];

            maxProduct = Math.max( maxProduct, Math.max(prefix, suffix));
        }
        return maxProduct;
    }


/*    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> triplet = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            int [] result = twoSum(nums, -nums[i], i);
            if(nums[i]+result[0]+ result[1]==0){
                List<Integer> list= new ArrayList<>();
                list.add(nums[i]);
                list.add(result[0]);
                list.add(result[1]);
                triplet.add(list);
                //return triplet;
            }
        }
        return triplet;
    }*/

 /*   public int[] twoSum(int[] numbers, int target, int skipIndex) {
        int result[]= new int[2];
        if(numbers.length ==0) return result;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<numbers.length;i++){
            if(i==skipIndex){
                //map.put(target-numbers[i],numbers[i]);
                continue;
            }
            if(map.containsKey(numbers[i])){
                    result[0] = map.get(numbers[i]);
                    result[1] = numbers[i];
                    return result;
            }else {
                map.put(target-numbers[i],numbers[i]);
            }
        }
        return result;
    }*/

    public List<List<Integer>> threeSum(int[] nums) {
        HashSet<List<Integer>> triplet = new HashSet<>();
        int n= nums.length;
        int left,right = n-1,sum=Integer.MIN_VALUE;

        java.util.Arrays.sort(nums);
        for(int i=0;i<n;i++){
            left = i+1;right=n-1;

            while(left<right){
                sum = nums[i] + nums[left]+nums[right];
                if(sum==0){
                    List<Integer> list= new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[left]);
                    list.add(nums[right]);
                    triplet.add(list);
                    left++;
                    right--;
                }
                else if(sum<0){
                    left++;
                }
                else{
                    right--;
                }
            }
        }
        return new ArrayList<>(triplet);
    }

    /*public int findMin(int[] nums) {
        int n=nums.length;
        int left=0,right=n-1;
        int result = 0;
        if(nums.length==0) {
            return result;
        }
        if(nums.length>0) {
            result=nums[0];
        }
        if(nums.length==1) {
            return result;
        }
        while(left<=right){
            if(nums[left]>nums[left+1]){
                result = nums[left+1];
                return result;
            }
            if(nums[right]<nums[right-1]){
                result = nums[right];
                return result;
            }
            else {
            left++;right--;
            }
        }
        return result;
    }*/

    public int findMin(int[] nums) {
        int n=nums.length;
        int left=0,right=n-1;
        int result=Integer.MIN_VALUE;
        while(left<right){
            int mid=(left+right)/2;

            if(nums[mid]>nums[right]){
                left=mid+1;
            }else{
                    right=mid;
            }
        }
        return nums[left];
    }

    public int search(int[] nums, int target) {
        int n=nums.length;
        int left=0,right=n-1;
        if(nums.length==0) return -1;
        //if(nums.length==1) return ;
        while(left<=right){

            int mid=(left+right)/2;

            if(nums[mid]==target) {
                return mid;
            }

            //left sorted portion
            if(nums[left] <=nums[mid]){

                if(target>=nums[left] && target<= nums[mid] ){
                    right=mid-1;
                }else {
                    left=mid+1;
                }
            }//right sorted portion
            else{
                if(target>=nums[mid] && target<= nums[right] ){
                    left=mid+1;
                }else {
                    right=mid-1;
                }
            }
        }
        return -1;
    }

    /*public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        HashMap<String, List<String>> map = new HashMap<>();

        for(String str:strs){
            String st= sortString(str);
            List<String> anagram= new ArrayList<>();
            if(map.containsKey(st)){
                anagram = map.get(st);
                anagram.add(str);
                map.put(st,anagram);
            }else{
                anagram.add(str);
                map.put(st,anagram);
            }

        }
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            result.add(entry.getValue());
        }

        return result;
    }*/
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs.length == 0) return new ArrayList();
        Map<String, List> ans = new HashMap<String, List>();
        int[] count = new int[26];
        for (String s : strs) {
            Arrays.fill(count, 0);
            for (char c : s.toCharArray()){
                count[c - 'a']++;
            }

            StringBuilder sb = new StringBuilder("");
            for (int i = 0; i < 26; i++) {
                sb.append('#');
                sb.append(count[i]);
            }
            String key = sb.toString();
            if (!ans.containsKey(key)){
                ans.put(key, new ArrayList());
            }
            ans.get(key).add(s);
        }
        return new ArrayList(ans.values());
    }

    public String sortString(String str){
        String result="";
        // 1. Convert the string to a character array
        char[] charArray = str.toCharArray();

        // 2. Sort the character array
        Arrays.sort(charArray);
        return new String(charArray);
    }
class TopKFrequentElement{
    int count;

    public TopKFrequentElement(int count, int num) {
        this.count = count;
        this.num = num;
    }

    public int getNum() {
        return num;
    }

    int num;

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

}
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i< nums.length;i++){
            if(map.containsKey(nums[i])){
                int count =0;
                count=map.get(nums[i]);
                count++;
                map.put(nums[i],count);
            } else{
                map.put(nums[i],1);
            }
        }
        List<Integer> [] bucksetSort= new List[nums.length+1];

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            Integer key = entry.getKey();
            Integer value = entry.getValue();
            if(bucksetSort[value]==null){
                bucksetSort[value]= new ArrayList<>();
            }
            bucksetSort[value].add(key);

        }
        int [] result = new int[k];
        int counter=0;
        for(int j=bucksetSort.length-1;j>=0 && counter < k ;j--){
            if(bucksetSort[j] !=null){
                for(Integer integer:bucksetSort[j]){
                    result[counter++]=integer;
                }
            }
        }
        return result;
    }

    public static void main(String arg[]){
        int [] nums = {5,1,3};int target = 5;
        //int [] nums = {4,5,6,7,0,1,2};int target = 0;
        //int [] nums = {5,1,3};int target = 5;
        System.out.println(new ArraysAlgo().search(nums,target));

        //int [] nums = {1,1,1,2,2,3};
        //int k = 2;
        //int [] nums = {-1,-1};
        //int k=1;


        //int []nums = {1,2,1,2,1,2,3,1,3,2};
        //int [] nums = {-1,-1};int k=1;
        //int [] nums = {5,3,1,1,1,3,73,1};int k = 2;
        /*int [] result = new ArraysAlgo().topKFrequent(nums,k);
        for(int res:result){
            System.out.println(res);
        }*/

        //String[] strs ={"eat","tea","tan","ate","nat","bat"};

        //String[] strs ={"cab","tin","pew","duh","may","ill","buy","bar","max","doc"};
        //expected - [["max"],["buy"],["doc"],["may"],["ill"],["duh"],["tin"],["bar"],["pew"],["cab"]]
        //           [[max], [buy],  , [doc] , [may], [duh, ill], [bar], [cab], [tin], [pew]

       /* List<List<String>> result = new ArraysAlgo().groupAnagrams(strs);

        for(List<String> str:result){
            System.out.println(str);
        }*/
        //int nums[] = {4,5,6,7,0,1,2};
        //int nums[] = {4,5,6,7,0,1,2};
        //int nums[] = {1};
        //int nums[] = {5,1,3};
        //System.out.println(new Arrays().search(nums,5));
        //int nums[] = {4,5,1,2,3};
        //int nums[] = {5,1,2,3,4};
        //int nums[] = {3,4,5,1,2};
        //int nums[] = {4,5,6,7,0,1,2};
        //int nums[] = {11,13,15,17};

        //int nums[] = {2,3,4,5,1};
        //int nums[] = {3,1,2};
        //System.out.println(new Arrays().findMin(nums));
        //int numbers[] = {2,-3,0,-2,-5,-5,-4,1,2,-2,2,0,2,-4,5,5,-10};
       //int numbers[] = {-1,0,1,2,-1,-4};
        //int numbers[] = {0,1,1};
        //int numbers[] = {2,7,11,15}, target = 9;
        //int numbers[] = {2,3,4}, target = 6;
        //int numbers[] = {0,0,3,4}, target = 0;
        /*List<List<Integer>> result = new Arrays().threeSum(numbers);
        //int result[] = new Arrays().twoSum(numbers,target);

        for(List<Integer> list:result){
            System.out.print("[");
            for(Integer ele:list){
                System.out.print(ele+" ");
            }
            System.out.println("]");


        }*/
        //int nums[]= {1,0,-1,2,3,-5,-2};
        //int nums[]= {2,3,-2,4};
        //int nums[]= {-3,-1,-1};
        //int nums[]= {-2,0,-1};
       //int nums[]= {0,2};
        //int nums[]= {-2,3,-4};
        //int nums[]= {3,-1,4};
        //int nums[]= {-3,0,1,-2};
        //int nums[]= {2,-5,-2,-4,3};
        //int nums[]= {-2,0,-1};
        //int nums[]= {-3,0,1,-2};

        //System.out.println(new Arrays().maxProduct(nums));
//        int nums[]= {-1,1,0,-3,3};
//        int result[] = new Arrays().productExceptSelf(nums);
//
//        for(int res:result){
//            System.out.println(res);
//        }


    }
}
