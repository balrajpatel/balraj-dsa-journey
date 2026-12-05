import java.util.*;
public class LongestRepeastingCharacterReplacement424{
    public static int characterReplacement(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        int i=0;
        int j =0;
        int maxfr = 0;
        int maxlen =0;
        while( j<s.length()){
            char ch = s.charAt(j);
            map.put(ch, map.getOrDefault(ch, 0)+1);
            maxfr = Math.max(maxfr, map.get(ch));
            if((j-i+1) - maxfr <=k){
                maxlen = Math.max(maxlen, j-i+1);
                j++;
            }else if((j-i+1) - maxfr >k){
                while((j-i+1) - maxfr >k){
                    if(map.containsKey(s.charAt(i))){
                        map.put(s.charAt(i), map.get(s.charAt(i))-1);
                        if(map.get(s.charAt(i))==0){
                            map.remove(s.charAt(i));
                        }
                    }
                    // here we are removing from map, so maxfr could have been changed
                    // we also needed to update here the maxfr;
                    // but not required(for this see striver's video);
                    i++;
                }
                j++;
            }
        }
        return maxlen;
    }
    public static void main(String[] args){
        String s = "ABAB";
        int k = 2;
        String s1 = "AABABBA";
        int k1 = 1;
        System.out.println(characterReplacement(s,k));
        System.out.println(characterReplacement(s1,k1));
       
    }
}
/*
You are given a string s and an integer k. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most k times.

Return the length of the longest substring containing the same letter you can get after performing the above operations.

 

Example 1:

Input: s = "ABAB", k = 2
Output: 4
Explanation: Replace the two 'A's with two 'B's or vice versa.
Example 2:

Input: s = "AABABBA", k = 1
Output: 4
Explanation: Replace the one 'A' in the middle with 'B' and form "AABBBBA".
The substring "BBBB" has the longest repeating letters, which is 4.
There may exists other ways to achieve this answer too.
 

Constraints:

1 <= s.length <= 105
s consists of only uppercase English letters.
0 <= k <= s.length
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
1,869,703/3.1M
Acceptance Rate
61.0%
*/