import java.util.*;
public class DeleteAndEarnHouseRobberApproach740{
    static int[] dp;
    public static int deleteAndEarn(int[] nums) {

        int max = 0;
        for(int x: nums){
            max = Math.max(max, x);
        }

        // here index represents == the elements 
        // and its values represents the points we get by deleting the element
        // those elements which are not present their points are stored as 0;

        int points[] = new int[max+1];
        dp = new int[points.length+1];
        Arrays.fill(dp, -1);
        for(int x: nums){
            points[x] += x;
        }

        return solve(0, points);
    }
    static int solve(int current, int[] points){
        if(current >= points.length){
            return 0;
        }

        if(dp[current]!=-1)return dp[current];

        int take =0, skip = 0;

        take = points[current] + solve(current +2, points);
        skip = solve(current+1, points);

        return dp[current] = Math.max(take, skip);
    }
    public static void main(String[] args){
        int[] nums = new int[]{3, 4, 2};
        int[] nums1 = new int[]{2, 2, 3, 3, 3, 4};
        System.out.println(deleteAndEarn(nums));      //6
        System.out.println(deleteAndEarn(nums1));   //9


    }
    
}