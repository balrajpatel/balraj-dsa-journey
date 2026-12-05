import java.util.*;
public class CountSubstrHavingAllThreeChars1358{
    public static int numberOfSubstrings(String s) {
        int i =0;
        int j =0;
        Map<Character, Integer>map = new HashMap<>();

        int count =0;

        while(j<s.length()){
            char ch = s.charAt(j);
            map.put(ch, map.getOrDefault(ch,0)+1);
            if(map.size()<3){
                j++;
            }else if(map.size()>=3){
                while(map.size()>=3){
                    count += s.length()-j;
                    map.put(s.charAt(i),map.get(s.charAt(i))-1);
                    if(map.get(s.charAt(i))==0){
                        map.remove(s.charAt(i));
                    }
                    i++;
                }
                j++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        String s = "abcabc";
        String s1 = "aaacb";
        System.out.println(numberOfSubstrings(s));
        System.out.println(numberOfSubstrings(s1));

    }
}
/*
Given a string s consisting only of characters a, b and c.

Return the number of substrings containing at least one occurrence of all these characters a, b and c.

 

Example 1:

Input: s = "abcabc"
Output: 10
Explanation: The substrings containing at least one occurrence of the characters a, b and c are "abc", "abca", "abcab", "abcabc", "bca", "bcab", "bcabc", "cab", "cabc" and "abc" (again). 
Example 2:

Input: s = "aaacb"
Output: 3
Explanation: The substrings containing at least one occurrence of the characters a, b and c are "aaacb", "aacb" and "acb". 
Example 3:

Input: s = "abc"
Output: 1
 

Constraints:

3 <= s.length <= 5 x 104
s only consists of 'a', 'b' or 'c' characters.
 
Seen this question in a real interview before?
1/6
*/
