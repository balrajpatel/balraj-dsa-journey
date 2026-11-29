import java.util.*;
public class FrogJump403{
    static Map<String, Boolean> map;
        static Boolean[][] dp;
    public static  boolean canCross(int[] stones) {
        if(stones[0] + 1 != stones[1])return false;
        // map = new HashMap<>();
        // return solve(1,1,stones);



        dp =new Boolean[stones.length][stones.length];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], null);
        }
        return solve1(1,1,stones);
        

        
    }
    // function give whether a frog can reach to end of stone
    //proivded at it as the currentJumpIndex and have taken prevJump units to reach currentJumpIndex;

    // static boolean solve(int currentJumpIndex, int prevJump, int[] stones){
    //     // ***** Problem:: since stones[i] can be 2^31 ==> prevJump can be difficult to memoize
    //     // wrong thinking;
    //     // derive range of prevJump;
    //     // since 1st jump === 1;
    //     // then next jump [1-1, 1, 1+1] = [0,1];== max take = 1
    //     // then next jump === [1,2] == max take 2
    //     // then next jump == [1,3] == see pattern 
    //     // at i th jump max jump i
    //     // ==> j == [1,stones.length-1];



    //     if(currentJumpIndex == stones.length -1 ){
    //         return true;
    //     }
    //     if(map.containsKey((char)('0'+ currentJumpIndex) + " " +(char)('0'+ prevJump)))
    //     {
    //     return map.get((char)('0'+ currentJumpIndex) + " " +(char)('0'+ prevJump));
    //     }
    //     for(int i = currentJumpIndex+1; i<stones.length; i++){
    //         int value1 = prevJump;
    //         int value2 = prevJump + 1;
    //         int value3 = prevJump  -1;
    //         if( stones[currentJumpIndex] + value1 == stones[i]){
    //             map.put( (char)('0'+ currentJumpIndex) + " " +(char)('0'+ prevJump),true );
    //             if(solve1(i,value1,stones)){
    //                 return true;
    //                 }
    //         }else if(stones[currentJumpIndex] + value2 == stones[i]){
    //             map.put( (char)('0'+ currentJumpIndex) + " " +(char)('0'+ prevJump) , true);
    //             if(solve1(i, value2, stones))return true;;
    //         }else if(stones[currentJumpIndex] + value3 == stones[i]){
    //             map.put( (char)('0'+ currentJumpIndex) + " " +(char)('0'+ prevJump), true );;
    //             if(solve1(i, value3, stones))return true;;
    //         }
    //     }
    //     map.put( (char)('0'+ currentJumpIndex) + " " +(char)('0'+ prevJump),false );
    //     return false;
    // }
    
    static boolean solve1(int currentJumpIndex, int prevJump, int[] stones){
        if(currentJumpIndex == stones.length -1 ){
            return true;
        }
         if (dp[currentJumpIndex][prevJump] != null) {
            return dp[currentJumpIndex][prevJump];
        }
       
        for(int i = currentJumpIndex+1; i<stones.length; i++){
            int value1 = prevJump;
            int value2 = prevJump + 1;
            int value3 = prevJump  -1;
            if( stones[currentJumpIndex] + value1 == stones[i]){
                dp[currentJumpIndex][prevJump] = true;
                if(solve1(i,value1,stones)){
                    return true;
                    }
            }else if(stones[currentJumpIndex] + value2 == stones[i]){
                dp[currentJumpIndex][prevJump] = true;
                if(solve1(i, value2, stones))return true;;
            }else if(stones[currentJumpIndex] + value3 == stones[i]){
                dp[currentJumpIndex][prevJump] = true;
                if(solve1(i, value3, stones))return true;;
            }
        }
        
        return dp[currentJumpIndex][prevJump] = false;
    }

    public static void main(String[] args){
        int[] stones = {0, 1, 3, 5, 6, 8, 12, 17}, stones1 = {0, 1, 2, 3, 4, 8, 9, 11};
        System.out.println(canCross(stones));  //true
        System.out.println(canCross(stones1)); //false

    }
}
/*
A frog is crossing a river. The river is divided into some number of units, and at each unit, there may or may not exist a stone. The frog can jump on a stone, but it must not jump into the water.

Given a list of stones positions (in units) in sorted ascending order, determine if the frog can cross the river by landing on the last stone. Initially, the frog is on the first stone and assumes the first jump must be 1 unit.

If the frog's last jump was k units, its next jump must be either k - 1, k, or k + 1 units. The frog can only jump in the forward direction.

 

Example 1:

Input: stones = [0,1,3,5,6,8,12,17]
Output: true
Explanation: The frog can jump to the last stone by jumping 1 unit to the 2nd stone, then 2 units to the 3rd stone, then 2 units to the 4th stone, then 3 units to the 6th stone, 4 units to the 7th stone, and 5 units to the 8th stone.
Example 2:

Input: stones = [0,1,2,3,4,8,9,11]
Output: false
Explanation: There is no way to jump to the last stone as the gap between the 5th and 6th stone is too large.
 

Constraints:

2 <= stones.length <= 2000
0 <= stones[i] <= 231 - 1
stones[0] == 0
stones is sorted in a strictly increasing order.
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
367,952/769.2K
Acceptance Rate
47.8%]
*/