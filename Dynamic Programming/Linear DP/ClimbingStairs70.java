import java.util.*;
public class ClimbingStairs70 {
    static int dp[];
    public static int climbStairs(int n) {

        dp = new int[n+1];
        Arrays.fill(dp, -1);
        return ways(n);
    }
    static int ways(int n){
        // here since  1 <= n <=45 ==> it means base case  n ==1 and n == 2 ( since we call two recurive )
        if(n <= 2) return  dp[n] = n;
        if(dp[n]!= -1){
            return dp[n];
        }
        return dp[n] = ways(n - 1) + ways(n-2);
    }
    public static void main(String[] args){
        System.out.println(climbStairs(2));
        System.out.println(climbStairs(3));
    }
}
/*
70. Climbing Stairs
Solved
Easy
Topics
premium lock icon
Companies
Hint
You are climbing a staircase. It takes n steps to reach the top.

Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top?

 

Example 1:

Input: n = 2
Output: 2
Explanation: There are two ways to climb to the top.
1. 1 step + 1 step
2. 2 steps
Example 2:

Input: n = 3
Output: 3
Explanation: There are three ways to climb to the top.
1. 1 step + 1 step + 1 step
2. 1 step + 2 steps
3. 2 steps + 1 step
 

Constraints:

1 <= n <= 45
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
5,663,817/10.4M
Acceptance Rate
54.5%
*/