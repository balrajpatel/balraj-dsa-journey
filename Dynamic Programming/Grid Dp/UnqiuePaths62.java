import java.util.*;
public class UnqiuePaths62{
    static int dp[][];
    public static int uniquePaths(int m, int n) {
        dp = new int[m][n];
        for(int i =0; i<m; i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(m-1,n-1);
    }

    static int solve(int i, int j){
        if(i==0 || j==0){
            return 1;
        }
        if(i<0 || j<0)return 0;

        if(dp[i][j]!= -1)return dp[i][j];
        return dp[i][j] = solve(i-1, j) + solve(i, j-1);
    }
    public static void main(String[] args){
        System.out.println(uniquePaths(3,7)); //28;
        System.out.println(uniquePaths(3,2)); //3;


    }
}
/*
There is a robot on an m x n grid. The robot is initially located at the top-left corner (i.e., grid[0][0]). The robot tries to move to the bottom-right corner (i.e., grid[m - 1][n - 1]). The robot can only move either down or right at any point in time.

Given the two integers m and n, return the number of possible unique paths that the robot can take to reach the bottom-right corner.

The test cases are generated so that the answer will be less than or equal to 2 * 109.

 

Example 1:


Input: m = 3, n = 7
Output: 28
Example 2:

Input: m = 3, n = 2
Output: 3
Explanation: From the top-left corner, there are a total of 3 ways to reach the bottom-right corner:
1. Right -> Down -> Down
2. Down -> Down -> Right
3. Down -> Right -> Down
 

Constraints:

1 <= m, n <= 100
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
3,140,668/4.7M
Acceptance Rate
67.5%
*/