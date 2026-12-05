import java.util.*;
public class FindAllAnagramsString438{
    public static List<Integer> findAnagrams(String s, String p) {
        Map<Character, Integer> map = new HashMap<>() ;
        for(char ch:p.toCharArray()){
            map.put(ch,map.getOrDefault(ch, 0)+1);
        }
        int count = map.size();

        List<Integer> ans =new ArrayList<>();
        int i =0;
        int j =0;
        while(j<s.length()){
            char ch = s.charAt(j);
            if(map.containsKey(ch)){
                map.put(ch, map.get(ch)-1);
                if(map.get(ch) == 0){
                count--;}
            }



            
            if(j-i+1 <p.length()){
                j++;
            }else if(j-i+1 == p.length()){
                if(count == 0){
                    ans.add(i);
                }


                // removing cal regarding char at i // since it is not a part of next sliding window
                // 1st if it was 
                char ch1 = s.charAt(i);
                if(map.containsKey(ch1)){
                    map.put(ch1, map.get(ch1)+1);
                    if(map.get(ch1) == 1){
                        count++;
                    }
                }
                i++;
                j++;
            }

        }
        return ans;
    }
    public static void main(String[] args){
        String s = "cbaebabacd";
        String p = "abc";
        String s1 = "abab";
        String p1 = "ab";
        System.out.println(findAnagrams(s,p).toString());    // (0,6)
        System.out.println(findAnagrams(s1,p1).toString());  // [0,1,2]

    }
}

/*
438. Find All Anagrams in a String
Solved
Medium
Topics
premium lock icon
Companies
Given two strings s and p, return an array of all the start indices of p's anagrams in s. You may return the answer in any order.

 

Example 1:

Input: s = "cbaebabacd", p = "abc"
Output: [0,6]
Explanation:
The substring with start index = 0 is "cba", which is an anagram of "abc".
The substring with start index = 6 is "bac", which is an anagram of "abc".
Example 2:

Input: s = "abab", p = "ab"
Output: [0,1,2]
Explanation:
The substring with start index = 0 is "ab", which is an anagram of "ab".
The substring with start index = 1 is "ba", which is an anagram of "ab".
The substring with start index = 2 is "ab", which is an anagram of "ab".
 

Constraints:

1 <= s.length, p.length <= 3 * 104
s and p consist of lowercase English letters.
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
1,343,218/2.4M
Acceptance Rate
54.9%
*/