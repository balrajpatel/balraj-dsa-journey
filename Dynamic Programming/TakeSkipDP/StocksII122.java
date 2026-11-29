import java.util.*;
public class StocksII122{
    static int[][] dp;
    public static int maxProfit(int[] prices) {
    int maxProfit = 0;

    // for(int i = 1; i < prices.length; i++){
    //     if(prices[i] > prices[i-1]){
    //         maxProfit += prices[i] - prices[i-1];
    //     }
    // }
    // return maxProfit;
    // }
    dp = new int[prices.length][2];
    for(int i =0; i<dp.length; i++){
        Arrays.fill(dp[i], -1);
    }
    return solve(0,1, prices);
}
static int solve(int currentDay, int canBuy, int[] prices){
        if(currentDay==prices.length){
            return 0;
        }
        if(dp[currentDay][canBuy]!= -1)return dp[currentDay][canBuy];

        int buyStock =0,dBuyStock=0,sellStock=0,dSellStock=0;
        if(canBuy==1){
        buyStock = -prices[currentDay] + solve(currentDay+1, 0,prices);
        dBuyStock = solve(currentDay+1, 1, prices);
        return dp[currentDay][canBuy] = Math.max(buyStock, dBuyStock);
        
        }
        // only one of them will be the ans(since if and else ===> return statement in both)
        else{
            sellStock = prices[currentDay] + solve(currentDay+1, 1,prices);
            dSellStock = solve(currentDay +1, 0, prices);
            return dp[currentDay][canBuy]= Math.max(sellStock, dSellStock);
        }
    }
    public static void main(String[] args){
        int[] prices = new int[]{7, 1, 5, 3, 6, 4};
        int[] prices1 = new int[]{1, 2, 3, 4, 5};
        System.out.println(maxProfit(prices));  // 7
        System.out.println(maxProfit(prices1)); // 4
    }
}
/*
Description


Editorial
Editorial
Solutions
Solutions
Submissions
Code
Testcase
Testcase
Test Result
122. Best Time to Buy and Sell Stock II
Solved
Medium
Topics
premium lock icon
Companies
You are given an integer array prices where prices[i] is the price of a given stock on the ith day.

On each day, you may decide to buy and/or sell the stock. You can only hold at most one share of the stock at any time. However, you can sell and buy the stock multiple times on the same day, ensuring you never hold more than one share of the stock.

Find and return the maximum profit you can achieve.

 

Example 1:

Input: prices = [7,1,5,3,6,4]
Output: 7
Explanation: Buy on day 2 (price = 1) and sell on day 3 (price = 5), profit = 5-1 = 4.
Then buy on day 4 (price = 3) and sell on day 5 (price = 6), profit = 6-3 = 3.
Total profit is 4 + 3 = 7.
Example 2:

Input: prices = [1,2,3,4,5]
Output: 4
Explanation: Buy on day 1 (price = 1) and sell on day 5 (price = 5), profit = 5-1 = 4.
Total profit is 4.
Example 3:

Input: prices = [7,6,4,3,1]
Output: 0
Explanation: There is no way to make a positive profit, so we never buy the stock to achieve the maximum profit of 0.
 

Constraints:

1 <= prices.length <= 3 * 104
0 <= prices[i] <= 104
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
3,291,764/4.6M
Acceptance Rate
71.9%
*/