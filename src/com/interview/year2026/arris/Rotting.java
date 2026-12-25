package com.interview.year2026.arris;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class Rotting {
    public static void main(String[] args) {

        List<Integer> a1 = new ArrayList<>();
        List<Integer> ll = new LinkedList<>();
    }
    public static int orangesRotting(int[][] grid){
        int minutes = 0;
        int m = grid.length;
        int n = grid[0].length;
        while(true){
            int[][] copy = new int[m][n];
            boolean changed = false;
            for(int i = 0; i < m; i++){
                for(int j = 0; j < n; j++){
                    if(grid[i][j] == 2){
                        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
                        for(int[] d : dirs){
                            int x = i + d[0];
                            int y = j + d[1];
                            if(x>=0 && y>=0 && x<m && y<n && copy[x][y] == 1){
                                copy[x][y] = 2;
                                changed = true;
                            }
                        }
                    }
                }
                grid = copy;
                if(!changed) break;
                minutes++;
                if(minutes > m*n) break;
            }
            for(int[] row : grid){
                for(int v: row){
                    if(v == 1)
                        return -1;
                }
            }
            return minutes;
        }
    }

    public void streamExample(List<Integer> nums){
        nums.stream()
                .filter(n -> n%2 == 0)
                .map(n -> n*n)
                .collect(Collectors.toList());

        long count = nums.stream()
                .filter(n -> n > 4)
                .count();

    }
}
