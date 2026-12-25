package com.interview.year2026;

import java.util.*;
public class TopKFrequent {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);
        PriorityQueue<Map.Entry<Integer,Integer>> heap = new PriorityQueue<>(Map.Entry.comparingByValue());
        for (var e : freq.entrySet()) { heap.offer(e); if (heap.size() > k) heap.poll(); }
        int[] res = new int[k];
        for (int i = k-1; i >= 0; i--) res[i] = heap.poll().getKey();
        return res;
    }
    public static void main(String[] args) {
        TopKFrequent s = new TopKFrequent();
        System.out.println(Arrays.toString(s.topKFrequent(new int[]{1,1,1,2,2,3}, 2))); // [1,2]
    }
}