import java.util.*;
public class LongestPalindromicSubstring5{
    static Boolean[][] dp ;
    public static String longestPalindrome(String s) {
        dp = new Boolean[s.length()][s.length()];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], null);
        }
        int start = 0;
        int maxLen =1;
        for(int i =0; i<s.length(); i++){
            for(int j =i; j<s.length(); j++){
                if(solve(i,j, s)){
                    if(j - i + 1 > maxLen){
                        start = i;
                        maxLen = j-i+1; 
                    }
                }
            }
        }
        return s.substring(start, start+maxLen);
    }

    // palindromic substring using endoint interval;
    static boolean solve(int i, int j, String s){
       if(i >= j) return true;

        if(dp[i][j] != null)return dp[i][j];
        if(s.charAt(i) == s.charAt(j)){
            if(solve(i+1, j-1, s)){
                return dp[i][j] = true;
            }
            else {
                return dp[i][j] = false;
            }
        }
        return dp[i][j] = false ; // since i, j chars are not equal;
    }
    public static void main(String[] args){
        String s = "babad";
        String s1 = "cbbd";
        System.out.println(longestPalindrome(s));
        System.out.println(longestPalindrome(s1));
       
    }
}