package com.interview;

class Solution {
    public int maxProduct(int[] nums) {
        int max = 0;
        if(nums.length >=2){
            for(int i=0; i<nums.length; i++){
                for(int j = i+1; j < nums.length; j++){
                    if(max < ((nums[i] - 1) * (nums[j] - 1))){
                        max = (nums[i] - 1) * (nums[j] - 1);
                    }
                }
            }
        }
        return max;
    }
}