import java.util.*;
public class HouseRobberII213{
    static int[] dp, dp1;
    public static int rob(int[] nums) {
        dp = new int[nums.length];
        dp1  = new int[nums.length];
        Arrays.fill(dp, -1);
        Arrays.fill(dp1, -1);
        if(nums.length == 1) return nums[0];
        return Math.max(solve(0, nums), solve1(1, nums));
    }

    static int solve(int cHouse, int[] nums){
        if(cHouse >= nums.length-1){
            return 0;
        }
        if(dp[cHouse]!= -1)return dp[cHouse];
        int take =0;
        take = nums[cHouse] +solve(cHouse+2, nums);

        int skip = solve(cHouse+1, nums);

        return  dp[cHouse] = Math.max(take, skip);
    }
    static int solve1(int cHouse, int[] nums){
        if(cHouse >= nums.length){
            return 0;
        }
        if(dp1[cHouse] != -1)return dp1[cHouse];
        int take =0;
        take = nums[cHouse] +solve1(cHouse+2, nums);

        int skip = solve1(cHouse+1, nums);

        return dp1[cHouse] = Math.max(take, skip);
    }
    public static void main(String[] args){
        int[] nums = new int[]{2, 3, 2};
        int[] nums1 = new int[]{1, 2, 3, 1};
        System.out.println(rob(nums)); //3
        System.out.println(rob(nums1));  //4
            }
}
/*
You are a professional robber planning to rob houses along a street. Each house has a certain amount of money stashed. All houses at this place are arranged in a circle. That means the first house is the neighbor of the last one. Meanwhile, adjacent houses have a security system connected, and it will automatically contact the police if two adjacent houses were broken into on the same night.

Given an integer array nums representing the amount of money of each house, return the maximum amount of money you can rob tonight without alerting the police.

 

Example 1:

Input:
int[] nums = new int[]{2, 3, 2};

Output: 3
Explanation: You cannot rob house 1 (money = 2) and then rob house 3 (money = 2), because they are adjacent houses.
Example 2:

Input:
int[] nums = new int[]{1, 2, 3, 1};

Output: 4
Explanation: Rob house 1 (money = 1) and then rob house 3 (money = 3).
Total amount you can rob = 1 + 3 = 4.
Example 3:

Input:
int[] nums = new int[]{1, 2, 3};

Output: 3
 

Constraints:

1 <= nums.length <= 100
0 <= nums[i] <= 1000
*/