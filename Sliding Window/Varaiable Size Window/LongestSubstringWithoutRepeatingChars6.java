import java.util.*;
public class LongestSubstringWithoutRepeatingChars6{
     public static int lengthOfLongestSubstring(String s) {
        int i =0;
        int  j=0;
        int max =0;
        Map<Character, Integer> map = new HashMap<>();
        while(j<s.length()){
            char ch = s.charAt(j);
            map.put(ch, map.getOrDefault(ch,0)+1);

            if(map.size() == j-i+1){
                max = Math.max(max, j-i+1);
                j++;

            }else if(map.size() <j-i+1){    // 3rd condition map.size() > j-i+1 ==> not possible just think;
                while(map.size() <j-i+1){
                    char ch1 = s.charAt(i);
                    if(map.containsKey(s.charAt(i))){
                        map.put(ch1, map.getOrDefault(ch1,0)-1);
                        if(map.get(ch1)<=0){
                            map.remove(ch1);
                        }
                    }
                    i++;
                }

                j++;

            }
        }

        return max;
    }
    public static void main(String[] args){
    String s = "abcabcbb";
    String s1 = "bbbbb";
    System.out.println(lengthOfLongestSubstring(s));
    System.out.println(lengthOfLongestSubstring(s1));

    }
}

/*
Given a string s, find the length of the longest substring without duplicate characters.

 

Example 1:

Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.
Example 2:

Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.
Example 3:

Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.
 

Constraints:

0 <= s.length <= 105
s consists of English letters, digits, symbols and spaces.
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
10,660,281/26.5M
Acceptance Rate
40.2%
*/