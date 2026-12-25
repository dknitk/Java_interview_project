package com.interview.year2026;

public class ReverseString {

    public static void main(String[] args) {
        System.out.println("Reverse String");
        String str = "adsadqwdqwdqasd";
        int count = 0;
        char[] chars = str.toCharArray();
        int l = 0;
        int r = chars.length - 1;

        while(l < r){
            char temp = chars[l];
            chars[l] = chars[r];
            chars[r] = temp;
            l++;
            r--;
        }
        // Step 3: char array -> String
        String reversed = new String(chars);
        // or String reversed = String.valueOf(chars);
        System.out.println(reversed); // ardnemrahD

        String reversed2 = new StringBuilder(str).reverse().toString();
        System.out.println(reversed);

        if(reversed.equals(reversed)){
            System.out.println("Perfect match");
        }else{
            System.out.println("Not a Perfect Match");
        }

    }
}
