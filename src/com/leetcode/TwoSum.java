package com.leetcode;

import java.util.Arrays;

public class TwoSum {
    public static void main(String[] args) {
        int [] nums = {2,7,11,15}; // [11,2,15,7]
        int target = 9;
        System.out.println("Original Array: "+ Arrays.toString(nums) + " , Target: " + target );
        int[] outcome1 = brueteForce(nums, target);
        System.out.println("Outcome from BruiteForce : "+ Arrays.toString(outcome1));
    }
    private static int[] brueteForce(int [] nums, int target){
        for(int i = 0; i < nums.length; i++){
            for(int j = i + 1; j < nums.length; j++){
                if(nums[i] + nums[j] == target){
                    return new int[]{i, j};
                }
            }
        }
        return new int[] {-1, -1};
    }
}
