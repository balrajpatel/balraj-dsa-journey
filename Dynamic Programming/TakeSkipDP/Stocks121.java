import java.util.*;
public class Stocks121{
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

    // we are keeping track of the maxProfit 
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
        System.out.println(maxProfit(prices)); //5
        System.out.println(maxProfit(prices1)); //0


    }
}