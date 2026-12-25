package com.interview.year2026;

import java.util.*;

public class NeedCodeExample {

    public static void main(String[] args) {
        int[] nums = {0,1,2,3,4,5,6,7,8,7};
        longestConsecutiveSeq(nums);

        boolean hasDuplicate = hasDuplicate(nums);
        System.out.println("Has Duplicate: "+ hasDuplicate);

        boolean isAnagram = validAnagram("Dharmendra", "Dharamendra");
        System.out.println("Is Anagram: "+ isAnagram);

        nums = new int[]{2,7,11,15};
        int target = 9;
        System.out.println(" Two Sum: "+ Arrays.toString(twoSum(nums, target)));
    }

    static int[] twoSum(int[] nums, int target){
        Map<Integer, Integer> map = new HashMap();
        for(int i = 0; i < nums.length; i++){
            int y = target - nums[i];
            map.put(i,nums[i]);
            if(map.containsKey(y)){
                return new int[]{map.get(y), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    static boolean validAnagram(String str1, String str2){

        /*if(str1.length() != str2.length()){
            return false;
        }
        Map<Character, Integer> str1Map = new HashMap<>();
        Map<Character, Integer> str2Map = new HashMap<>();
        for(int i = 0; i < str1.length(); i++){
            char c1 = str1.charAt(i);
            Integer v1 = 1;
            if(str1Map.containsKey(c1)){
                v1 = str1Map.get(c1)+1;
            }
            str1Map.put(c1 , v1);

            char c2 = str2.charAt(i);
            Integer v2 = 1;
            if(str2Map.containsKey(c2)){
                v2 = str2Map.get(c2)+1;
            }
            str2Map.put(c2 , v2);
        }
        System.out.println("Map1 : "+ str1Map);
        System.out.println("Map2 : "+ str2Map);
        if(str1Map.size() != str2Map.size()) return false;
        int count = str1Map.size();
        while(count != 0){
            count -= 1;
            // Iterate and compare Array
        }*/

        int[] count = new int[26]; // for a-z
        str1 = str1.toLowerCase();
        for(int i = 0; i < str1.length(); i++){
            char ch = str1.charAt(i);
            // ch - 'a' gives 0 for a, 1 for b, 25 for z
            // Example: 'h' - 'a' = 104 - 97 = 7
            count[ch - 'a'] += 1;
        }
        System.out.println(Arrays.toString(count));
        str2 = str2.toLowerCase();
        for(int i = 0; i < str2.length(); i++){
            char ch = str2.charAt(i);
            // ch - 'a' gives 0 for a, 1 for b, 25 for z
            // Example: 'h' - 'a' = 104 - 97 = 7
            count[ch - 'a'] -= 1;
        }
        System.out.println(Arrays.toString(count));

        for(int num : count){
            if(num != 0){
                return false;
            }
        }

     return true;
    }
    private static boolean hasDuplicate(int[] nums){
        // Brute Force Method
        /*for(int i = 0; i< nums.length; i++){
            for(int j = i+1; j< nums.length; j++){
                if(nums[i] == nums[j]){
                    return true;
                }
            }
        }
        return false;*/
        Set<Integer> numSet = new HashSet();
        // Step 1: Add all numbers to Set for O(1) lookup
        for (int num : nums) {
            numSet.add(num);
        }
        if(nums.length != numSet.size()){
            return true;
        }
        return false;
    }

    private static void longestConsecutiveSeq(int[] nums) {
        int seq = 0;
        Set<Integer> numSet = new HashSet();
        // Step 1: Add all numbers to Set for O(1) lookup
        for (int num : nums) {
            numSet.add(num);
        }
        System.out.println("Original Set: "+ numSet);
        for(Integer num : numSet){
            if(!numSet.contains(num -1)){
                int current = num;
                int count = 1;
                while(numSet.contains((current+1))){
                    current +=1;
                    count+=1;
                }
                seq = Math.max(seq,count);
            }
        }
        System.out.println("Set : "+ seq);
    }
}
