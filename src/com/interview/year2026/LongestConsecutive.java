package com.interview.year2026;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutive {

    public int longestConsecutive(int[] nums){
        Set<Integer> set = new HashSet<>();
        for(int n : nums){
            set.add(n);
        }
        int longest = 0;
        for(int n : set){
            if(!set.contains(n-1)){
                int curr = n;
                int len = 1;
                while(set.contains(curr + 1)){
                    curr++;
                    len++;
                }
                longest = Math.max(longest, len);
            }
        }
        return longest;
    }
    public static void main(String[] args) {
        System.out.println(new LongestConsecutive().longestConsecutive(new int[]{100,4,200,1,3,2})); // 4
    }

}
