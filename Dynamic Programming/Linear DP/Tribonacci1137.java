import java.util.*;
public class Tribonacci1137{
    static int dp[];
    public static  int tribonacci(int n) {
        dp = new int[n+1];
        Arrays.fill(dp, -1);
        return trib(n);
    }

    static int trib(int n){
        if(n == 0)return  dp[n] = 0;
        if(n <= 2)return dp[n] = 1;
        if(dp[n]!= -1) return dp[n];

        return dp[n] = trib(n-1) + trib(n-2) + trib(n-3);
    }
    public static void main(String[] args){
        System.out.println(tribonacci(4));  // 4
        System.out.println(tribonacci(25));  // 1389537

    }
}