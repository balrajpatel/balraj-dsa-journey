import java.util.*;
public class UniquePathsII63{
    static int[][] dp;
    public static int uniquePathsWithObstacles(int[][] obstacleGrid) {
        if(obstacleGrid[0][0] == 1 || obstacleGrid[obstacleGrid.length-1][obstacleGrid[0].length-1]== 1)return 0;
        dp = new int[obstacleGrid.length+1][obstacleGrid[0].length+1];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(obstacleGrid.length-1, obstacleGrid[0].length-1, obstacleGrid);
    }
    static int solve(int i, int j, int[][] obstacleGrid){
        if(i==0 && j==0)return 1;
        if(i<0 || j<0)return 0;

        int count =0;

        if(dp[i][j] != -1)return dp[i][j];
        if(i-1 >=0 && obstacleGrid[i-1][j] ==0){
            count += solve(i-1,j, obstacleGrid);
        }
        if(j-1>= 0 && obstacleGrid[i][j-1] == 0){
            count += solve(i,j-1, obstacleGrid);
        }

        return dp[i][j]= count;
    }
    public static void main(String[] args){
        int[][] obstacleGrid = new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
        int[][] obstacleGrid1 = new int[][]{{0, 1}, {0, 0}};
        System.out.println(uniquePathsWithObstacles(obstacleGrid)); //2
        System.out.println(uniquePathsWithObstacles(obstacleGrid1)); //1

    }
}
/*
63. Unique Paths II
Solved
Medium
Topics
premium lock icon
Companies
Hint
You are given an m x n integer array grid. There is a robot initially located at the top-left corner (i.e., grid[0][0]). The robot tries to move to the bottom-right corner (i.e., grid[m - 1][n - 1]). The robot can only move either down or right at any point in time.

An obstacle and space are marked as 1 or 0 respectively in grid. A path that the robot takes cannot include any square that is an obstacle.

Return the number of possible unique paths that the robot can take to reach the bottom-right corner.

The testcases are generated so that the answer will be less than or equal to 2 * 109.

 

Example 1:


Input: obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]]
Output: 2
Explanation: There is one obstacle in the middle of the 3x3 grid above.
There are two ways to reach the bottom-right corner:
1. Right -> Right -> Down -> Down
2. Down -> Down -> Right -> Right
Example 2:


Input: obstacleGrid = [[0,1],[0,0]]
Output: 1
 

Constraints:

m == obstacleGrid.length
n == obstacleGrid[i].length
1 <= m, n <= 100
obstacleGrid[i][j] is 0 or 1.
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
1,663,227/3.7M
Acceptance Rate
45.4%
*/