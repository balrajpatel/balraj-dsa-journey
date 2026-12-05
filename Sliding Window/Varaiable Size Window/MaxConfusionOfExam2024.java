import java.util.*;
public class MaxConfusionOfExam2024{
     public static int maxConsecutiveAnswers(String answerKey, int k) {
         Map<Character, Integer> map = new HashMap<>();

        int i = 0, j = 0;
        int maxfr = 0;
        int maxlen = 0;
        while(j<answerKey.length()){
            char ch = answerKey.charAt(j);
            map.put(ch, map.getOrDefault(ch,0)+1);
            maxfr = Math.max(maxfr, map.get(ch));
            if((j-i+1) - maxfr <=k){
                maxlen = Math.max(maxlen, j-i+1);
                j++;
            }else if((j-i+1)-maxfr >k){
                while((j-i+1)-maxfr >k){
                    if(map.containsKey(answerKey.charAt(i))){
                        map.put(answerKey.charAt(i), map.get(answerKey.charAt(i))-1);
                        if(map.get(answerKey.charAt(i))==0){
                            map.remove(answerKey.charAt(i));
                        }
                    }

                    //here maxfr could have changed as the map is being changed
                    // but not needed to change (see in strive's video of 424 que);
                    i++;
                }
                j++;
            }


        }
        return maxlen;
    }
    public static void main(String[] args){
        String answerKey = "TTFF";
        int k = 2;String answerKey1 = "TFFT";
        int k1= 1;
        System.out.println(maxConsecutiveAnswers(answerKey, k));
        System.out.println(maxConsecutiveAnswers(answerKey1, k1));

    }
}