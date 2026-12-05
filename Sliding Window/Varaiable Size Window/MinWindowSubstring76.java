import java.util .*;
public class MinWindowSubstring76{
     public static String minWindow(String s, String t) {
    if(t.length() > s.length() || t.isEmpty()){
        return "";
    }
      Map<Character, Integer> map = new HashMap<>();
      for(char ch: t.toCharArray()){
        map.put(ch,map.getOrDefault(ch,0)+1);

      }
      int count = map.size ();

        int min = Integer.MAX_VALUE;
        int mini =0;
        int minj= 0;
      int i =0;
      int j =0;
      while( j<s.length()){
        char ch = s.charAt(j);
        if(map.containsKey(ch)){
            map.put(ch,  map.get(ch)-1);
            if(map.get(ch)==0){
                count--;
            }
        }
        if(count != 0){
            j++;
        }else if(count ==0){
            while(count ==0){
                if(j-i+1<min){
                    mini=i;
                    minj = j;
                    min = j-i+1;
                }
                if(map.containsKey(s.charAt(i))){
                    if(map.get(s.charAt(i))<0){
                        map.put(s.charAt(i), map.get(s.charAt(i))+1);
                        i++;
                        
                    }else{
                        map.put(s.charAt(i), map.get(s.charAt(i)) + 1);
                        count++;
                        i++;
                    }
                }else{
                     i++; 
                }
            }
            j++;
        }
      }

     return min == Integer.MAX_VALUE
        ? ""
        : s.substring(mini, minj+1);
    }
    public static void main(String[] args){
        String s = "ADOBECODEBANC", t = "ABC";
        String s1 = "a", t1 = "a";
        String s2 = "a", t2 = "aa";
        System.out.println(minWindow(s,t));
        System.out.println(minWindow(s1,t1));
        System.out.println(minWindow(s2,t2));

    }
}