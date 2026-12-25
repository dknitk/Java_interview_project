package com.interview.year2026.arris;

public class MaxSubArraySum {
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;
        System.out.println(maxSubArraySum(arr, k));
    }
    public static int maxSubArraySum(int[] nums, int k){

        if(nums == null || k <= 0 || nums.length <= 0 || nums.length < k){
            throw new IllegalArgumentException("Invalid array or window size k");
        }
        int windowSum = 0;
        for(int i = 0; i < k; i++){
            windowSum += nums[i];
        }
        int maxSum = windowSum;
        for(int i = k; i < nums.length; i++){
            windowSum += nums[i] - nums[i - k];
            maxSum = Math.max(windowSum, maxSum);
        }
        return maxSum;
    }
}
