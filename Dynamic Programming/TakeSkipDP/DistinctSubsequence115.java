import java.util.*;
public class DistinctSubsequence115{
    static int[][] dp;
    public static int numDistinct(String s, String t) {
        dp = new int[s.length()][t.length()];
        //return solve(0, 0, "", s, t);
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(0,0,s,t);
    }

    // here tIdx is only increasing when the match is found
    // here we can reduce changing parameters to the curent and tIdx (temp not needed)
    // so when tIdx == t.length()-1 ==> found 1 way
    // this is the DP will be create;
    // static int solve(int current, int tIdx, String temp, String s, String t){
    //     if(temp.equals(t)){
    //         return 1;
    //     }

    //     if(current == s.length()){
    //         if(temp.equals(t))return 1;
    //         return 0;
    //     }

    //     int count =0;
    //     // take
    //     if(s.charAt(current) ==t.charAt(tIdx) ){
    //         count += solve(current+1, tIdx+1, temp + s.charAt(current), s,t);
    //     }
    //     //skip
    //     count += solve(current+1, tIdx, temp, s, t);
    //     return count;
    // }

    static int solve(int current, int tIdx, String s, String t){
        if(tIdx == t.length()){
            return 1;
        }

        if(current == s.length()){
            if(tIdx == t.length())return 1;
            return 0;
        }

        int count =0;
        if(dp[current][tIdx]!= -1)return dp[current][tIdx];

        //take
        if(s.charAt(current) == t.charAt(tIdx)){
            count += solve(current+1, tIdx+1, s,t);
        }

        //skip
        count += solve(current+1, tIdx, s,t);

        return dp[current][tIdx] = count;

    }
    public static void main(String[] args){
        String s = "rabbbit";
        String t = "rabbit";
        String s1 = "babgbag";
        String t1 = "bag";
        System.out.println(numDistinct(s,t));  //3
        System.out.println(numDistinct(s1,t1)); // 5

    }
}