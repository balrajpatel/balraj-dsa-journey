import java.util.*;
public class PaintingFenceGFG{
    static int[] dp;

    public static int countWays(int n, int k) {
       dp = new int[n+1];
       Arrays.fill(dp, -1);
        // code here.
        return solveTab(n, k);
        
       // return solve(n, k);
        
    }
    
    static int solve(int n ,int k){
       if(n==1)return dp[n] = k;
       if(n == 2)return dp[n] = k*k;
       
       if(dp[n]!= -1){
           return dp[n];
       }
       return dp[n] = (k-1)*(solve(n-2, k) + solve(n-1,k));
    }
    static int solveTab(int n, int k){
        if(n==1)return k;
        if(n==2)return k*k;
        int[] dp = new int[n+1];
        dp[1] = k;
        dp[2] = k*k;
        for(int i =3; i<= n; i++){
            dp[i] = (k-1)*(dp[i-2] + dp[i-1]);
        }
        
        return dp[n];
    }
        // NAIVE RECURSIVE APPROACH with dp;
    /* static int solve(int current, int prev2, int prev1, int n, int[] colors){
        if(current==n){
            return dp1[current][prev2][prev1] = 1;
        }
        
        if(dp1[current][prev2][prev1]!= -1)return dp1[current][prev2][prev1];
        
        int count  = 0;
        for(int i =0; i<colors.length; i++){
            if(current==0 || current == 1){
                count += solve(current+1, prev1, colors[i], n, colors);
            }
            else {
                if(prev2 !=prev1){
                    count += solve(current+1, prev1, colors[i], n, colors);
                }
                
                if(prev2==prev1 && prev1!=colors[i]){
                    count += solve(current+1, prev1, colors[i], n, colors);
                }
            }
            
        }
        return dp1[current][prev2][prev1] = count;
        
    }
    */
    public static void main(String[] args){
        System.out.println(countWays(3,2));  //6
        System.out.println(countWays(2,4)); //16

    }
}
/*
Painting the Fence
Solved
Difficulty: MediumAccuracy: 32.89%Submissions: 139K+Points: 4Average Time: 40m
Given a fence with n posts and k colours, find out the number of ways of painting the fence so that not more than two consecutive posts have the same colours.
Answers are guaranteed to be fit into a 32 bit integer.

Examples:

Input: n = 3, k = 2 
Output: 6
Explanation: Let the 2 colours be 'R' and 'B'. We have following possible combinations:
1. RRB
2. RBR
3. RBB
4. BRR
5. BRB
6. BBR
Input: n = 2, k = 4 
Output: 16
Explanation: After coloring first post with 4 possible combinations, you can still color next posts with all 4 colors. Total possible combinations will be 4x4=16
Constraints:

1 ≤ n ≤ 300
1 ≤ k ≤ 105
*/