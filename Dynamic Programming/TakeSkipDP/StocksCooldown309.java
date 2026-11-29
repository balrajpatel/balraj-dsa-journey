import java.util.*;
public class StocksCooldown309{
    static int[][][] dp;
    public static int maxProfit(int[] prices) {
        dp = new int[prices.length][2][2];
        for(int i =0; i< dp.length; i++){
            for(int j =0; j<2; j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        return solve(0, 1, 0, prices);
    }
    static int solve(int currentDay, int canBuy, int cooldown, int[] prices){
        if(currentDay==prices.length){
            return 0;
        }
        if(dp[currentDay][canBuy][cooldown] != -1)return dp[currentDay][canBuy][cooldown];
        int buyProfit = 0, dBuyProfit =0, sellProfit =0, dSellProfit =0;
        // **** returning in all three because each return is caused due to any of the state change;
        // or you can return everything in the end // but with this i have to compare every profit
        // and then return the max overall;

        if(canBuy==1){
            if(cooldown == 1){
                dBuyProfit = solve(currentDay+1, 1, 0, prices);
                return dp[currentDay][canBuy][cooldown] = dBuyProfit; // since can't buy;
            }
            else {
                buyProfit = -prices[currentDay] + solve( currentDay+1, 0, 0, prices);
                dBuyProfit = solve(currentDay+1, 1, 0, prices);
                return dp[currentDay][canBuy][cooldown] = Math.max(buyProfit, dBuyProfit);
            }
            
        }else{
            sellProfit = prices[currentDay] + solve(currentDay+1, 1, 1, prices);
            dSellProfit = solve(currentDay +1, 0, 0, prices);
            return dp[currentDay][canBuy][cooldown] = Math.max(sellProfit, dSellProfit);
        }
    }
    public static void main(String[] args){
        int[] prices = new int[]{1, 2, 3, 0, 2};
        int[] prices1 = new int[]{1};
        System.out.println(maxProfit(prices));  // 3
        System.out.println(maxProfit(prices1)); // 0
    }
}
/*
You are given an array prices where prices[i] is the price of a given stock on the ith day.

Find the maximum profit you can achieve. You may complete as many transactions as you like (i.e., buy one and sell one share of the stock multiple times) with the following restrictions:

After you sell your stock, you cannot buy stock on the next day (i.e., cooldown one day).
Note: You may not engage in multiple transactions simultaneously (i.e., you must sell the stock before you buy again).

 

Example 1:

Input: prices = [1,2,3,0,2]
Output: 3
Explanation: transactions = [buy, sell, cooldown, buy, sell]
Example 2:

Input: prices = [1]
Output: 0
 

Constraints:

1 <= prices.length <= 5000
0 <= prices[i] <= 1000
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
847,660/1.3M
Acceptance Rate
63.0%
*/