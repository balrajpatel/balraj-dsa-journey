import java.util.*;
public class MinPathSum64{
    static int[][] dp;
    public static int minPathSum(int[][] grid) {
        dp= new int[grid.length+1][grid[0].length+1];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(grid.length-1, grid[0].length-1, grid);
    }
    static int solve(int i, int j, int[][] grid){

        if(i==0 && j==0) return grid[i][j];
        if(i<0 || j<0)return Integer.MAX_VALUE;
        if(dp[i][j] != -1)return dp[i][j];
        return dp[i][j] = Math.min(solve(i-1,j, grid), solve(i,j-1, grid)) + grid[i][j];
    }
    public static void main(String[] args){
        int[][] grid = new int[][]{{1, 3, 1}, {1, 5, 1}, {4, 2, 1}};
        int[][] grid1 = new int[][]{{1, 2, 3}, {4, 5, 6}};
        System.out.println(minPathSum(grid)); //7
        System.out.println(minPathSum(grid1)); //12

    }
}
/*
Given a m x n grid filled with non-negative numbers, find a path from top left to bottom right, which minimizes the sum of all numbers along its path.

Note: You can only move either down or right at any point in time.

 

Example 1:


Input: grid = [[1,3,1],[1,5,1],[4,2,1]]
Output: 7
Explanation: Because the path 1 → 3 → 1 → 1 → 1 minimizes the sum.
Example 2:

Input: grid = [[1,2,3],[4,5,6]]
Output: 12
 

Constraints:

m == grid.length
n == grid[i].length
1 <= m, n <= 200
0 <= grid[i][j] <= 200
 
Seen this question in a real interview before?
1/6
*/