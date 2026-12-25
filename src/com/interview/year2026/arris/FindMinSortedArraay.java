package com.interview.year2026.arris;

public class FindMinSortedArraay {
    public static void main(String[] args) {
        int nums[] = {4,5,6,7,1,2};
        System.out.println(findMin(nums));
    }
    public static int findMin(int[] nums){
        int l = 0, r = nums.length - 1;
        while(l < r){
            int m = l + (r - l)/2;
            if(nums[m] > nums[r]){
                l = m + 1;
            }else{
                r = m;
            }
        }
        return nums[l];
    }
}
