import java.util.*;
public class PermutationInString567{
    public static boolean checkInclusion(String s1, String s2) {
        int k = s1.length();
        int i=0;
        int j =0;
        Map<Character, Integer> map = new HashMap<>();
        for(int l =0; l<s1.length(); l++){
            map.put(s1.charAt(l), map.getOrDefault(s1.charAt(l),0)+1);
        }
        int count = map.size();
        while(j<s2.length()){
            char ch = s2.charAt(j);
            if(map.containsKey(ch)){
                map.put(ch, map.get(ch)-1);
                if(map.get(ch)==0){
                    count--;
                }
            }

            if(j-i+1 <s1.length()){
                j++;
            }else if(j-i+1 == s1.length()){
                if(count==0){
                    return true;
                }
                char ch1 = s2.charAt(i);
                if(map.containsKey(ch1)){
                    map.put(ch1, map.get(ch1)+1);

                    if(map.get(ch1)==1)count++;
                }
                i++;
                j++;
            }
        }

        return false;
    }
    public static void main(String[] args){
        String s1 = "ab";
        String s2 = "eidbaooo";
        String s11 = "ab";
        String s22 = "eidboaoo";
        System.out.println(checkInclusion(s1,s2));
        System.out.println(checkInclusion(s11,s22));

    }
}
/*
Given two strings s1 and s2, return true if s2 contains a permutation of s1, or false otherwise.

In other words, return true if one of s1's permutations is the substring of s2.

 

Example 1:

Input: s1 = "ab", s2 = "eidbaooo"
Output: true
Explanation: s2 contains one permutation of s1 ("ba").
Example 2:

Input: s1 = "ab", s2 = "eidboaoo"
Output: false
 

Constraints:

1 <= s1.length, s2.length <= 104
s1 and s2 consist of lowercase English letters.
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
1,704,124/3.4M
Acceptance Rate
50.1%
*/