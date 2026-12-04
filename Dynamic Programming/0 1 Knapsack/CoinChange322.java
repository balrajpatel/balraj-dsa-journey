import java.util.*;
public class CoinChange322{
    static int[][] dp ;
    public static int coinChange(int[] coins, int amount) {
        dp = new int[coins.length+1][amount+1];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], Integer.MAX_VALUE);
                                // not -1 because we are returning -1 in case of no possible ans;
        }
        return solve(0,0, amount, coins);
    }
    static int solve(int current, int cAmt, int amount, int[] coins){
        if(cAmt == amount)return 0;
        if(current == coins.length){
            if(cAmt == amount)return 0;
            return -1;
        }
        if(dp[current][cAmt] != Integer.MAX_VALUE)return dp[current][cAmt];
        // take 
        boolean ansFound = false;
        int ans = Integer.MAX_VALUE;

        // here error 
        // cAmt + coins[current] <= amount // since coints[current] can be max value and adding to it becomes -ve so

        if(coins[current]<= amount -cAmt){
            int s1 = solve(current, cAmt + coins[current], amount, coins);
            if(s1 != -1){
                ans = Math.min(ans, s1+1);
                ansFound = true;
            }
        }
        int skip = solve(current+1, cAmt, amount, coins);
        if(skip!= -1){
            ans = Math.min(ans, skip);
            ansFound = true;
        }
        return dp[current][cAmt]= ansFound==true?ans:-1;


    }
    public static void main(String[] args){
        int[] coins = new int[]{1, 2, 5};
        int amount = 11;
        int[] coins1 = new int[]{2};
        int amount1 = 3;
        System.out.println(coinChange(coins, amount)); //3
        System.out.println(coinChange(coins1, amount1)); //-1
    }
}