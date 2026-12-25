package com.interview.year2026.arris;

import java.util.HashSet;
import java.util.Set;

public class LongestSubString {
    public static void main(String[] args) {
        System.out.println("abcabcbb :: "+longestSubString("abcabcbb"));
        System.out.println("bbbbb :: "+longestSubString("bbbbb"));
        System.out.println("pwwkew :: "+longestSubString("pwwkew"));
    }

    public static int longestSubString(String s){

        if(s == null || s.length() == 0){
            return 0;
        }
        int left = 0, maxLength = 0;
        Set<Character> window = new HashSet<>();

        for(int right = 0; right < s.length(); right++){
            char currentChart = s.charAt(right);
            while (window.contains(currentChart)){
                window.remove(s.charAt(left));
                left++;
            }
            window.add(currentChart);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}
