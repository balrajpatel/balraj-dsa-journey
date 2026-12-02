import java.util.*;
public class StoneGameII1140{
    static int[][][] dp;
    public static int stoneGameII(int[] piles) {
        int n = piles.length+1;
        dp = new int[n][2][n];
        for(int i =0;i<dp.length; i++){
            for(int j =0; j<2;j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        return solveForAlice(0, 1, 1, piles);
    }
    // alice == 1, bob = 0;
    static int solveForAlice(int current, int person, int M, int[] piles){
        if(current>= piles.length){
            return  0;
        }
        
        // solveforalice is called for both alice and bob
        // if alice plays it tries to maximise it so inisitalise result with min
        // if bob plays it gives worst result to alice ---> inisitalise result with Max;

        if(dp[current][person][M] != -1)return dp[current][person][M];
        int result = (person==1)?-1:Integer.MAX_VALUE;

        int stones = 0;
        for(int x = 1; x<= Math.min(2*M, piles.length-current); x++){
            stones += piles[current+x-1];
            if(person == 1){
            result = Math.max(result, stones + solveForAlice(current+x, 0, Math.max(x,M), piles));
            }
            else {
                result = Math.min(result, solveForAlice(current+x, 1, Math.max(x,M), piles));
            }
        }
        return dp[current][person][M] = result;


    }
    public static void  main(String[] args){
        int[] piles = new int[]{2, 7, 9, 4, 4};
        int[] piles1 = new int[]{1, 2, 3, 4, 5, 100};
        System.out.println(stoneGameII(piles)); //10
        System.out.println(stoneGameII(piles1)); //40

    }
}