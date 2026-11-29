import java.util.*;
public class StocksIII123{
    static int[][][] dp ;

    public static  int maxProfit(int[] prices) {
        dp = new int[prices.length][2][2];
        for(int i =0; i<dp.length; i++){
            for(int j =0; j<2; j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        return solve(0, 1, 0, prices);
    }
                            // canBuy taken, not canSell 
                            // beacause we 1st need to tell perform buy that's why;
    static int solve(int currentDay, int canBuy, int transactions, int[] prices){
        if(currentDay== prices.length){
            return 0;
        }
        if(transactions == 2 ){
            return 0;
        }
        if(dp[currentDay][canBuy][transactions] != -1)return dp[currentDay][canBuy][transactions];
        int buyProfit =0, dBuyProfit =0, sellProfit = 0, dSellProfit =0;
        if(canBuy == 1){
            buyProfit = -prices[currentDay] + solve(currentDay+1, 0, transactions, prices);
            dBuyProfit = solve(currentDay+1, 1, transactions, prices);
            return dp[currentDay][canBuy][transactions] = Math.max(buyProfit, dBuyProfit);
        }else {
            sellProfit = +prices[currentDay] + solve(currentDay+1, 1, transactions +1,prices );
            dSellProfit = solve(currentDay+1, 0, transactions, prices);
            return dp[currentDay][canBuy][transactions] = Math.max(sellProfit, dSellProfit);
        }
        
    }
    public static void main(String[] args){
        int[] prices = new int[]{3, 3, 5, 0, 0, 3, 1, 4};
        int[] prices1 = new int[]{1, 2, 3, 4, 5};        
        System.out.println(maxProfit(prices));  // 6
        System.out.println(maxProfit(prices1)); // 4
    }
}
/*
You are given an array prices where prices[i] is the price of a given stock on the ith day.

Find the maximum profit you can achieve. You may complete at most two transactions.

Note: You may not engage in multiple transactions simultaneously (i.e., you must sell the stock before you buy again).

 

Example 1:

Input: prices = [3,3,5,0,0,3,1,4]
Output: 6
Explanation: Buy on day 4 (price = 0) and sell on day 6 (price = 3), profit = 3-0 = 3.
Then buy on day 7 (price = 1) and sell on day 8 (price = 4), profit = 4-1 = 3.
Example 2:

Input: prices = [1,2,3,4,5]
Output: 4
Explanation: Buy on day 1 (price = 1) and sell on day 5 (price = 5), profit = 5-1 = 4.
Note that you cannot buy on day 1, buy on day 2 and sell them later, as you are engaging multiple transactions at the same time. You must sell before buying again.
Example 3:

Input: prices = [7,6,4,3,1]
Output: 0
Explanation: In this case, no transaction is done, i.e. max profit = 0.
 

Constraints:

1 <= prices.length <= 105
0 <= prices[i] <= 105
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
1,072,585/1.9M
Acceptance Rate
55.1%
*/