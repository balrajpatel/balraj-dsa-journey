import java.util.*;
public class LongestSubstringWitkKUniqueCharsGFG{
    public static int longestKSubstr(String s, int k) {
        // code here
        Map<Character, Integer> map = new HashMap<>();
        int i =0;
        int j =0;
        int max=-1;
        while(j<s.length()){
            map.put(s.charAt(j), map.getOrDefault(s.charAt(j),0)+1);
            if(map.size()<k){
                j++;
            }else if(map.size()==k){
                max= Math.max(max, j-i+1);
                j++;
            }else if(map.size() >k){
                while(map.size()>k){
                    map.put(s.charAt(i),map.get(s.charAt(i))-1);
                    if(map.get(s.charAt(i))<=0){
                        map.remove(s.charAt(i));
                    }
                    i++;
                }
                if(map.size()==k){
                    max = Math.max(max, j-i+1);
                }
                
                j++;
            }
        }
        return max;
    }
    public static void main(String[] args){
        String ss = "aabacbebebe";
        int k =3;
        System.out.println(longestKSubstr(ss,k)); //7
        String s= "aaaa";
        int l  = 2;
         System.out.println(longestKSubstr(s,l)); //2
       
    }
}