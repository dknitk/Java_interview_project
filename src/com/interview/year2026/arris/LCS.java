package com.interview.year2026.arris;

public class LCS {
    public static void main(String[] args) {
        int lcsCount = lcsEasy("abcde", "ace", 5,3);
        System.out.println(lcsCount);
    }
    public static int lcsEasy(String a, String b, int i, int j){
        if(i == 0 || j == 0)
            return 0;
        if(a.charAt(i - 1) == b.charAt(j - 1)){
            return 1 + lcsEasy(a,b,i-1,j-1);
        }else{
            return Math.max(lcsEasy(a,b,i-1,j), lcsEasy(a,b,i,j-1));
        }
    }
}
