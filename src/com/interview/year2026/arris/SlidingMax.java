package com.interview.year2026.arris;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class SlidingMax {
    public static void main(String[] args) {
        System.out.println("Max in Sub String");
        System.out.println(Arrays.toString(maxSlidingBF(new int[]{1,3,-1,-3,5,3,6,7}, 3)));
    }
    public static int[] maxSlidingBF(int[] nums, int k){
        int n = nums.length;
        int[] ans = new int[n-k+1];
        for(int i=0; i<= n-k; i++){
            int max = Integer.MIN_VALUE;
            for(int j = i; j < i+k; j++){
                max = Math.max(max, nums[j]);
            }
            ans[i] = max;
        }
        return ans;
    }

    public static int[] maxSlidingDQ(int[] nums, int k){
        int[] ans = new int[nums.length - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();
        for(int i = 0; i < nums.length; i++){
            while(!dq.isEmpty() && dq.peekFirst() <= i - k)
                dq.pollFirst();
            while(!dq.isEmpty() && nums[dq.peekLast()] <= nums[i])
                dq.pollLast();
            dq.offerLast(i);
            if(i >= k - 1)
                ans[i-k+1] = nums[dq.peekFirst()];
        }
        return ans;
    }

}
