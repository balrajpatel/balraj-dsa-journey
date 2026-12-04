import java.util.*;
public class LastStoneWeightII1049{
    static int[][] dp;
    public static int lastStoneWeightII(int[] stones) {
        int sum =0;
        for(int x: stones){
            sum+=x;
        }
        int target = sum/2;
        dp = new int[stones.length+1][target+1];
        for(int i =0;i<dp.length;i++){
            Arrays.fill(dp[i], -1);
        }
        return sum -  2*solve(0,0,target,stones);
    }
    /*

    Logic:::  x==y ==> both destorys 
    //    x<=y ===> x-y there ===> in short we want to have min diff b/t all x and y;
    // since min possible we in end we want


    In Last Stone Weight II (LeetCode 1049), we divide all stones into two subsets:
        - Subset 1 has sum s1
        - Subset 2 has sum s2.
        Our objective is:
        min (s1 -s2)
        Since:
            S1 + S2 = TotalSum

        We can rewrite:

         s1 - s2 = TotalSum - 2*s2;

        Therefore, we need to: {Find a subset sum closest to  TotalSum/2}
*/
    static int solve(int current, int cSum, int subsetSum, int[] stones){
        if(current == stones.length){
            return 0;
        }
        if(cSum == subsetSum)return 0;
        if(dp[current][cSum] != -1)return dp[current][cSum];
        int take =0;
        int skip =0;
        if(cSum + stones[current] <= subsetSum){
            take = stones[current] + solve(current+1, cSum + stones[current], subsetSum, stones);
        }
        skip = solve(current+1, cSum, subsetSum, stones);
        return dp[current][cSum] = Math.max(skip, take);
    }
    public static void main(String[] args){
        int[] stones = new int[]{2, 7, 4, 1, 8, 1}; //1
        int[] stones1 = new int[]{31, 26, 33, 21, 40}; // 5
        System.out.println(lastStoneWeightII(stones));
        System.out.println(lastStoneWeightII(stones1));


    }
}