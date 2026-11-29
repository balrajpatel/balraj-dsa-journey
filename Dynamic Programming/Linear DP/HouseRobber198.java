import java.util.*;
public class HouseRobber198 {
    static int[] dp ;
    public static int rob(int[] nums) {
        dp = new int[nums.length+1];
        Arrays.fill(dp, -1);
        return solve(0,nums);
    }

    //gives the max profit obtained from current ownwards
    static int solve(int current, int[] nums ){
        if(current >=nums.length){
        return dp[nums.length] = 0;
        // if current == last+1, ==> no profit
        }

        if(dp[current]!=-1){
            return dp[current];
        }else {
            int take = 0, skip = 0;
            if(current+2< nums.length && dp[current+2]!=-1){
                take = nums[current] + dp[current+2];
            }else {
                take = nums[current] + solve(current+2, nums);
            }
            if(current + 1 <nums.length && dp[current+1]!=-1){
                skip = dp[current+1];

            }else {
                skip = solve(current+1, nums);
            }
        return dp[current] = Math.max(take, skip);
        }
    }


    // // recursive // intutive === just memoize it
    // static int solve(int current, int[] nums){
    //     if(current >= nums.length){
    //         return 0;
    //     }

    //     return Math.max( nums[current] + solve(current +2, nums), solve(current + 1, nums));
    // }
     public static void main(String[] args) {

        int[][] testCases = {
            {2, 7, 9, 3, 1},
            {1, 2, 3, 1},
            {2, 1, 1, 2},
            {1},
            {2, 7},
            {5, 3, 4, 11, 2},
            {0, 0, 0, 0},
            {10, 1, 1, 10}
        };

        int[] expected = {
            12,
            4,
            4,
            1,
            7,
            16,
            0,
            20
        };


        for (int i = 0; i < testCases.length; i++) {

            System.out.println("Test Case " + (i + 1));

            System.out.println("Input: " +
                    Arrays.toString(testCases[i]));

            System.out.println("Expected: " + expected[i]);

            int actual = rob(testCases[i]);

            System.out.println("Actual:   " + actual);

            System.out.println(
                    actual == expected[i] ? "PASS" : "FAIL"
            );

            System.out.println("--------------------------------");
        }
    }
}