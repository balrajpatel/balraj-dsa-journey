import java.util.*;
public class MinCostToMergeStones1000{
    static int[] prefix;
    static int K;
    static int INF = 1000000000;
    static int dp[][][];
    public static int mergeStones(int[] stones, int k) {
         if ((stones.length - 1) % (k - 1) != 0) {
            return -1;
         }
         K = k;
        prefix = new int[stones.length + 1];

        for(int i =0; i<stones.length; i++){
            prefix[i+1] = prefix[i] + stones[i];
        }
        dp = new int[stones.length+1][stones.length+1][k+1];
        for(int i =0; i<dp.length; i++){
            for(int j =0; j<dp[i].length; j++){

                Arrays.fill(dp[i][j], -1);
            }
        }
        return solve(0,stones.length-1,1, stones);
    }
    static int sum(int i, int j){
        return prefix[j+1] - prefix[i];
    }

    static int solve(int i, int j, int p, int[] stones){
        
        if(i==j)return p==1? 0:INF;
        
        if (j - i + 1 < p) {
            return INF;
        }
        if(dp[i][j][p]!= -1)return dp[i][j][p];
        if(p==1){
            int cost =   solve(i,j, K, stones);
            if(cost!=INF){
            cost += sum(i,j);
            return dp[i][j][p] = cost;
            }
            return dp[i][j][p] = INF;
        }else {
            int costp = Integer.MAX_VALUE;
            for(int s = i; s<j; s += K-1){
                int left = solve(i,s, 1, stones);
                int right = solve(s+1, j, p-1, stones);
                
                if(left==INF || right== INF){
                    continue;
                }
                costp = Math.min(left+right, costp);
            }
            return dp[i][j][p]= costp;
        }
    }
    public static void main(String[] args){
        int[] stones = new int[]{3, 2, 4, 1};
        int k = 2;
        int[] stones1 = new int[]{3, 2, 4, 1};
        int k1 = 3;
        System.out.println(mergeStones(stones, k)); //20
        System.out.println(mergeStones(stones1, k1)); //-1


    }

}
/*
There are n piles of stones arranged in a row. The ith pile has stones[i] stones.

A move consists of merging exactly k consecutive piles into one pile, and the cost of this move is equal to the total number of stones in these k piles.

Return the minimum cost to merge all piles of stones into one pile. If it is impossible, return -1.

 

Example 1:

Input: stones = [3,2,4,1], k = 2
Output: 20
Explanation: We start with [3, 2, 4, 1].
We merge [3, 2] for a cost of 5, and we are left with [5, 4, 1].
We merge [4, 1] for a cost of 5, and we are left with [5, 5].
We merge [5, 5] for a cost of 10, and we are left with [10].
The total cost was 20, and this is the minimum possible.
Example 2:

Input: stones = [3,2,4,1], k = 3
Output: -1
Explanation: After any merge operation, there are 2 piles left, and we can't merge anymore.  So the task is impossible.
Example 3:

Input: stones = [3,5,1,2,6], k = 3
Output: 25
Explanation: We start with [3, 5, 1, 2, 6].
We merge [5, 1, 2] for a cost of 8, and we are left with [3, 8, 6].
We merge [3, 8, 6] for a cost of 17, and we are left with [17].
The total cost was 25, and this is the minimum possible.
 

Constraints:

n == stones.length
1 <= n <= 30
1 <= stones[i] <= 100
2 <= k <= 30
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
57,751/121.6K
Acceptance Rate
47.5%
*/