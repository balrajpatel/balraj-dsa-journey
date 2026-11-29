import java.util.*;
public class DecodeWays91{
    static int[] dp;
    public static int numDecodings(String s) {
        dp = new int[s.length() +1];
        Arrays.fill(dp, -1);// we fill with -1 because ways can't be negative;
        return solve(0, s);
    }
    // gives no of ways to decode from current to end;
    static int solve(int current, String s){
        if(s.length() == current){
            return dp[current] = 1;
        }
        if(dp[current] != -1){
            return dp[current];
        }
        int count = 0;
        char  ch = s.charAt(current);
        if(ch == '0'){
            return dp[current] = 0; //     since no ways to decode 0 and after if i we take single char // for double we can decode it;
        }else {
            // wrong // why + 1 === wrong
            // as we want ways, we just find 1 alphabet deocding ===> 
            // if we reach the end through this path we get i way so
            //  this only 1char decoding way = solve( cur -1 );
            count  +=  solve(current+1, s);
        }
        if(current + 1< s.length()){
            int n = Integer.parseInt(s.substring(current, current +2));
            if(n >=10 && n<=26){
                count += solve(current + 2, s);
            }

        }


        return dp[current] = count;
    }
    public static void main(String[] args){
        System.out.println(numDecodings("226"));
        System.out.println(numDecodings("06"));
    
    }


}

/*
Why do we return 0 immediately?
if (s.charAt(current) == '0') {
    return dp[current] = 0;
}


Because reaching an index containing 0 means we cannot start a valid decoding from that index.

There is no valid way to decode the remaining suffix independently.

Remember this rule:
- 0 at the current index → 0 ways.
- 10 or 20 → Valid two-digit decoding.
- 30, 40, ..., 90 → Invalid two-digit decoding.
*/



/*You have intercepted a secret message encoded as a string of numbers. The message is decoded via the following mapping:

"1" -> 'A'

"2" -> 'B'

...

"25" -> 'Y'

"26" -> 'Z'

However, while decoding the message, you realize that there are many different ways you can decode the message because some codes are contained in other codes ("2" and "5" vs "25").

For example, "11106" can be decoded into:

"AAJF" with the grouping (1, 1, 10, 6)
"KJF" with the grouping (11, 10, 6)
The grouping (1, 11, 06) is invalid because "06" is not a valid code (only "6" is valid).
Note: there may be strings that are impossible to decode.

Given a string s containing only digits, return the number of ways to decode it. If the entire string cannot be decoded in any valid way, return 0.

The test cases are generated so that the answer fits in a 32-bit integer.

 

Example 1:

Input: s = "12"

Output: 2

Explanation:

"12" could be decoded as "AB" (1 2) or "L" (12).

Example 2:

Input: s = "226"

Output: 3

Explanation:

"226" could be decoded as "BZ" (2 26), "VF" (22 6), or "BBF" (2 2 6).

Example 3:

Input: s = "06"

Output: 0

Explanation:

"06" cannot be mapped to "F" because of the leading zero ("6" is different from "06"). In this case, the string is not a valid encoding, so return 0.

 

Constraints:

1 <= s.length <= 100
s contains only digits and may contain leading zero(s).
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
1,786,531/4.6M
Acceptance Rate
38.9%
*/