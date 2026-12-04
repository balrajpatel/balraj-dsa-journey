import java.util.*;
public class CoinChangeII518{
    static int dp[][];
    public static int change(int amount, int[] coins) {
        dp = new int[coins.length+1][amount+1];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(0,0,amount, coins);
    }
    static int solve(int current, int cAmt, int amount, int[] coins){
        if(cAmt == amount)return 1;
        if(current == coins.length){
            if(cAmt == amount)return 1;
            return 0;
        }
        if(dp[current][cAmt] != -1)return dp[current][cAmt];
        // take 
        int ans = Integer.MAX_VALUE;

        // here error 
        // cAmt + coins[current] <= amount // since coints[current] can be max value and adding to it becomes -ve so
        int take = 0;
        if(coins[current]<= amount -cAmt){
            take = solve(current, cAmt + coins[current], amount, coins);
        }
        int skip = solve(current+1, cAmt, amount, coins);
        
        return dp[current][cAmt]= take+skip;


    }
    public static void main(String[] args){
        int amount = 5;
        int[] coins = new int[]{1, 2, 5};
        int amount1 = 3;
        int[] coins1 = new int[]{2};
        System.out.println(change(amount, coins)); //4
        System.out.println(change(amount1, coins1)); //0

    }
}