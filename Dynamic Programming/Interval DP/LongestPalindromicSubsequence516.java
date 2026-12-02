import java.util.*;
public class LongestPalindromicSubsequence516{
    static int[][] dp;
    public static int longestPalindromeSubseq(String s) {
        dp = new int[s.length()][s.length()];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(0, s.length()-1, s);
    }
    static int solve(int i, int j, String s){
        if(i >j){
            return 0;
        }
        if(i == j){
            return 1; // since single character;
        }
        if(dp[i][j] != -1)return dp[i][j];

        if(s.charAt(i) == s.charAt(j)){
            return dp[i][j] = 2 + solve( i+1, j-1, s);
        }else {
            return dp[i][j] =  Math.max(solve(i+1, j, s),
                            solve(i,j-1, s));
        }
    }
    public static void main(String[] args){
        String s = "bbbab";
        String s1 = "cbbd";
        System.out.println(longestPalindromeSubseq(s)); //4
        System.out.println(longestPalindromeSubseq(s1)); //2
         
    }
}
/*
Given a string s, find the longest palindromic subsequence's length in s.

A subsequence is a sequence that can be derived from another sequence by deleting some or no elements without changing the order of the remaining elements.

 

Example 1:

Input:
String s = "bbbab";

Output: 4
Explanation: One possible longest palindromic subsequence is "bbbb".
Example 2:

Input:
String s = "cbbd";

Output: 2
Explanation: One possible longest palindromic subsequence is "bb".
 

Constraints:

1 <= s.length <= 1000
s consists only of lowercase English letters.
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
856,805/1.3M
Acceptance Rate
66.1%
*/