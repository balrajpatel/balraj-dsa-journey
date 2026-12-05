import java.util.*;
public class CountAnagramsGFG{
    static int search(String pat, String txt) {
        // code here
        
        // Map<Character, Integer> map = new HashMap<>();
        // for(int i =0; i<pat.length(); i++){
        //     map.put(pat.charAt(i), map.getOrDefault(pat.charAt(i),0)+1);
        // }
        
        
        // Map<Character, Integer> cal = new HashMap<>();
        // int count =0;
        // int i =0;
        // int j =0;
        // while(j<txt.length()){
            
        //     cal.put(txt.charAt(j), cal.getOrDefault(txt.charAt(j),0) +1);
            
        //     if(j-i+1 < pat.length()){
        //         j++;
                
        //     }else if(j-i+1 == pat.length()){
                
        //         if(cal.equals(map)){
        //             count++;
                    
        //         }
        //         char ch = txt.charAt(i);
        //         cal.put(ch, cal.get(ch) -1);
                
        //         if(cal.get(ch) <=0){
        //             cal.remove(ch);
        //         }
        //         i++;
        //         j++;
        //     }
        // }
        
        // return count;
            
            
            String s = new String(txt);
            String p = new String(pat);
        
        Map<Character, Integer> map = new HashMap<>() ;
                for(char ch:p.toCharArray()){
                    map.put(ch,map.getOrDefault(ch, 0)+1);
                }
                int count = map.size();

                int ans =0;
                int i =0;
                int j =0;
                while(j<s.length()){
                    char ch = s.charAt(j);
                    if(map.containsKey(ch)){
                        map.put(ch, map.get(ch)-1);
                        if(map.get(ch) == 0){
                        count--;
                    }

                    }


                    if(j-i+1 <p.length()){
                        j++;
                    }else if(j-i+1 == p.length()){
                        if(count == 0){
                            ans++;
                        }
                        // removing cal regarding char at i // since it is not a part of next sliding window
                        // 1st    that char hs >1 count ==> -- it ==> since ch at i don't contribute it to that next window
                        
                        
                        // 2nd  if that char has 0 count==> no char ==> increment it  also increment the count++; as in 
                        //in next window that char has come;
    
                        // since we would have done count--; in the current window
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
        String txt = "forxxorfxdofr", pat = "for";  
        System.out.println(search(pat, txt));  //3

    }
}


/*
Count Occurences of Anagrams
Solved
Difficulty: MediumAccuracy: 48.09%Submissions: 115K+Points: 4
Given a word pat and a text txt. Return the count of the occurrences of anagrams of the word in the text.

Example 1:

Input: txt = "forxxorfxdofr", pat = "for"
Output: 3
Explanation: for, orf and ofr appears in the txt, hence answer is 3.
Input: txt = "aabaabaa", pat = "aaba"
Output: 4
Explanation: aaba is present 4 times in txt.
Constraints:

txt consists only of lowercase English alphabets
pat consists only of lowercase English alphabets
1 ≤ |pat| ≤ |txt| ≤ 105
*/