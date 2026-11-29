import java.util.*;
public class StocksI121 {
    public static int maxProfit(int[] prices) {
        return solve(0, Integer.MAX_VALUE, 0, prices);
    }
    // returns the final maximum profit after processing indices i through n-1, given the accumulated state.

    // function calculates maxProfit upto the currentDay, and calls next day to cal its own
    // in the end, each day's max profit has been cal. then we return then overall maxProfit;
    // it goes backword to each function call ;
    // static int solve(int currentDay, int minPrice, int maxProfit , int[] prices){
    //     if(currentDay == prices.length){
    //         return maxProfit;
    //     }

    //     minPrice = Math.min(minPrice, prices[currentDay]);
    //     int profit = prices[currentDay] - minPrice;
    //     maxProfit = Math.max(profit, maxProfit);
    //     return solve(currentDay +1, minPrice, maxProfit, prices);
    // }

    static int solve(int currentDay, int minPrice, int maxProfit, int[] prices){
        if(currentDay == prices.length){
            return maxProfit;
        }

        int profit = 0;
        minPrice = Math.min(minPrice, prices[currentDay]);
        profit = prices[currentDay] - minPrice;
        maxProfit = Math.max(maxProfit, profit);
        return solve(currentDay+1, minPrice, maxProfit, prices);
        
    }
    public static void main(String[] args){
        int[] prices = new int[]{7, 1, 5, 3, 6, 4};
        int[] prices1 = new int[]{7, 6, 4, 3, 1};    
        System.out.println(maxProfit(prices));
        System.out.println(maxProfit(prices1));

        }
}
/*
You are given an array prices where prices[i] is the price of a given stock on the ith day.

You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.

Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.

 

Example 1:

Input: prices = [7,1,5,3,6,4]
Output: 5
Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.
Example 2:

Input: prices = [7,6,4,3,1]
Output: 0
Explanation: In this case, no transactions are done and the max profit = 0.
 

Constraints:

1 <= prices.length <= 105
0 <= prices[i] <= 104
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
8,870,702/15.4M
Acceptance Rate
57.6%
*/