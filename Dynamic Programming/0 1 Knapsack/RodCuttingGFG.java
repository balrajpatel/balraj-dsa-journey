import java.util.*;
public class RodCuttingGFG{
    static int[][] dp;
    public static int cutRod(int[] price) {
        // code here
        dp = new int[price.length+1][price.length+1];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(0, 0,price.length, price);
        
    }
    static int solve(int current, int curLen, int len, int[] price){
        if(curLen == len ){
            return 0;
        }
        if(current == price.length){
            return 0;
        }
        if(dp[current][curLen] != -1)return dp[current][curLen];
        
        int take = 0, skip =0;                  // since len is one based;
        if( curLen + current+1 <= len){
            take = price[current] + solve(current, curLen + current+1, len, price);
        }
        
        skip = solve(current+1, curLen, len, price);
        return dp[current][curLen]= Math.max(take, skip);
        
    }
    public static void main(String[] args){
        int price[] = {1, 5, 8, 9, 10, 17, 17, 20};
        System.out.println(cutRod(price)); //2
 
        int price1[] = {3, 5, 8, 9, 10, 17, 17, 20};
        System.out.println(cutRod(price1)); //24

    }
}