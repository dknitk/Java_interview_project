package com.interview.year2026;

public class Palimdrome {
    public static void main(String[] args) {
        String s =  "A man, a plan, a canal: Panama";
        System.out.println(isPalindrome(s));
    }
    public static boolean isPalindrome(String s){

        if(s == null || s.length() <= 1){
            return true;
        }
        int left = 0;
        int right = s.length() - 1;
        while (left < right){
            char cLeft = s.charAt(left);
            char cRight = s.charAt(right);

            if(!Character.isLetterOrDigit(cLeft)){
                left++;
            }
            else if(!Character.isLetterOrDigit(cRight)){
                right--;
            }else {
                if(Character.toLowerCase(cLeft) != Character.toLowerCase(cRight)){
                    return false;
                }
                left++;
                right--;
            }

        }
return true;
    }
}
