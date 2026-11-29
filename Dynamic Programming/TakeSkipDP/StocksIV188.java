import java.util.*;
public class StocksIV188{
    static int[][][] dp ;
    public static int maxProfit(int k, int[] prices) {
        dp = new int[prices.length][2][k];
        for(int i =0; i<dp.length; i++){
            for(int j =0; j<2; j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        return solve(0, 1, 0, k, prices);
    }
                            // canBuy taken not canSell 
                            // beacause we 1st need to tell perform buy that's why;
    static int solve(int currentDay, int canBuy, int transactions, int k, int[] prices){
        if(currentDay== prices.length){
            return 0;
        }
        if(transactions == k ){
            return 0;
        }
        if(dp[currentDay][canBuy][transactions] != -1)return dp[currentDay][canBuy][transactions];
        int buyProfit =0, dBuyProfit =0, sellProfit = 0, dSellProfit =0;
        if(canBuy == 1){
            buyProfit = -prices[currentDay] + solve(currentDay+1, 0, transactions,k, prices);
            dBuyProfit = solve(currentDay+1, 1, transactions, k, prices);
            return dp[currentDay][canBuy][transactions] = Math.max(buyProfit, dBuyProfit);
        }else {
            sellProfit = +prices[currentDay] + solve(currentDay+1, 1, transactions +1, k, prices );
            dSellProfit = solve(currentDay+1, 0, transactions, k, prices);
            return dp[currentDay][canBuy][transactions] = Math.max(sellProfit, dSellProfit);
        }
        
    }
    public static void main(String[] args){
        int k = 2;
        int[] prices = new int[]{2, 4, 1};
        int k1 = 2;
        int[] prices1 = new int[]{3, 2, 6, 5, 0, 3};        
        System.out.println(maxProfit(k, prices));  // 2
        System.out.println(maxProfit(k1, prices1)); // 7
    }
}
/*
You are given an integer array prices where prices[i] is the price of a given stock on the ith day, and an integer k.

Find the maximum profit you can achieve. You may complete at most k transactions: i.e. you may buy at most k times and sell at most k times.

Note: You may not engage in multiple transactions simultaneously (i.e., you must sell the stock before you buy again).

 

Example 1:

Input: k = 2, prices = [2,4,1]
Output: 2
Explanation: Buy on day 1 (price = 2) and sell on day 2 (price = 4), profit = 4-2 = 2.
Example 2:

Input: k = 2, prices = [3,2,6,5,0,3]
Output: 7
Explanation: Buy on day 2 (price = 2) and sell on day 3 (price = 6), profit = 6-2 = 4. Then buy on day 5 (price = 0) and sell on day 6 (price = 3), profit = 3-0 = 3.
*/