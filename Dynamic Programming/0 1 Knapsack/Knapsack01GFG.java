import java.util.*;
public class Knapsack01GFG{
    static int dp[][];
    public static int knapsack(int W, int val[], int wt[]) {
        
        dp = new int[val.length+1][W+1];
        for(int i = 0; i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }
        // code here
        return solve(0,0,W, val, wt);
        
    }
    static int solve(int current, int curW, int W, int[] val, int wt[]){
        if(current == val.length){
            return 0;
        }
        
        if(dp[current][curW] != -1)return dp[current][curW];
        int take = 0, skip =0;
        if(curW + wt[current] <=W){
            take += val[current] + solve(current+1, curW + wt[current], W, val, wt);
        }
        
        // skip
        skip = solve(current+1, curW, W, val, wt);
        return dp[current][curW] =  Math.max(take, skip);
    }
     public static void main(String[] args) {

        int[][] values = {
            {1, 2, 3},
            {1, 2, 3},
            {10, 40, 30, 50},
            {10},
            {10, 20, 30},
            {10, 20, 30, 40},
            {60, 100, 120},
            {10, 10, 10, 10},
            {5, 10, 15, 20},
            {1, 100, 1, 100}
        };

        int[][] weights = {
            {4, 5, 1},
            {4, 5, 6},
            {5, 4, 2, 3},
            {5},
            {1, 2, 3},
            {2, 3, 4, 5},
            {10, 20, 30},
            {1, 2, 3, 4},
            {1, 2, 3, 4},
            {1, 5, 1, 5}
        };

        int[] capacities = {
            4, 3, 5, 4, 3, 5, 50, 5, 5, 6
        };

        int[] expected = {
            3, 0, 80, 0, 30, 40, 220, 20, 25, 101
        };

        for (int i = 0; i < capacities.length; i++) {

            int actual = knapsack(capacities[i], values[i], weights[i]);

            System.out.println("------------------------------------");
            System.out.println("Test Case : " + (i + 1));
            System.out.println("Capacity  : " + capacities[i]);
            System.out.println("Values    : " + Arrays.toString(values[i]));
            System.out.println("Weights   : " + Arrays.toString(weights[i]));
            System.out.println("Expected  : " + expected[i]);
            System.out.println("Actual    : " + actual);
            System.out.println("Result    : " + (actual == expected[i] ? "PASS" : "FAIL"));
        }
    }
}
/*
0 - 1 Knapsack Problem
Solved
Difficulty: MediumAccuracy: 31.76%Submissions: 636K+Points: 4
Given two arrays, val[] and wt[], where each element represents the value and weight of an item respectively, and an integer W representing the maximum capacity of the knapsack (the total weight it can hold).

Put the items into the knapsack such that the total value obtained is maximum without exceeding the capacity W.

Note: You can either include an item completely or exclude it entirely — fractional selection of items is not allowed. Each item is available only once.

Examples :

Input: W = 4, val[] = [1, 2, 3], wt[] = [4, 5, 1]
Output: 3
Explanation: Choose the last item, which weighs 1 unit and has a value of 3.
Input: W = 3, val[] = [1, 2, 3], wt[] = [4, 5, 6] 
Output: 0
Explanation: Every item has a weight exceeding the knapsack's capacity (3).
Input: W = 5, val[] = [10, 40, 30, 50], wt[] = [5, 4, 2, 3] 
Output: 80
Explanation: Choose the third item (value 30, weight 2) and the last item (value 50, weight 3) for a total value of 80.
Constraints:

1 ≤ W, val.size(), val[i], wt[i] ≤ 103
wt.size() = val.size()
*/