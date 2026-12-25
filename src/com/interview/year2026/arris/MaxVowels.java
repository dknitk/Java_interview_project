package com.interview.year2026.arris;

public class MaxVowels {
    public static void main(String[] args) {
        System.out.println("Vowel Check");
        int max = maxVowel("abciiidef", 3);
        System.out.println("Max Vowel in Substring::"+max);

        int max1 = maxVowelBruteForce("abciiidef", 3);
        System.out.println("Max Vowel in Substring Brute Force::"+max1);
    }

    public static boolean isVowel(char c){
        return c=='a'||c=='e'||c=='i'||c=='o'||c=='u';
    }
    public static int maxVowel(String s, int k){
        int count = 0, max = 0;
        for(int i = 0; i < s.length(); i++){
            if(isVowel(s.charAt(i)))
                count++;
            if(i >= k && isVowel(s.charAt(i-k)))
                count--;
            if(i >= k-1)
                max = Math.max(max, count);
        }
        return max;
    }

    public static int maxVowelBruteForce(String s, int k){
        int max = 0;
        for(int i = 0; i <= s.length()-k; i++){
            int count = 0;
            for(int j = i; j < i+k; j++){
                if(isVowel(s.charAt(j)))
                    count++;
            }
            max = Math.max(max, count);
        }
        return max;
    }
}
