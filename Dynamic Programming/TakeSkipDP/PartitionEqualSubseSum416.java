import java.util.*;
public class PartitionEqualSubseSum416{
    static Boolean dp[][];

    public static boolean canPartition(int[] nums) {
        int sum = 0;

        for (int x : nums) {
            sum += x;
        }

        if (sum % 2 != 0) return false;

        int target = sum / 2;

        dp = new Boolean[nums.length][target + 1];

        return solve(0, target, nums);
    }

    static boolean solve(int current, int target, int[] nums) {

        if (target == 0) {
            return true;
        }

        if (current == nums.length) {
            return false;
        }

        if (dp[current][target] != null) {
            return dp[current][target];
        }

        boolean take = false;

        if (nums[current] <= target) {
            take = solve(current + 1, target - nums[current], nums);
        }

        boolean skip = solve(current + 1, target, nums);

        return dp[current][target] = take || skip;
    }
    public static void main(String[] args){
        int[] nums = new int[]{1, 5, 11, 5};
        int[] nums1 = new int[]{1, 2, 3, 5};
        System.out.println(canPartition(nums)); // true
        System.out.println(canPartition(nums1)); // false

    }
    
}
/*
Given an integer array nums, return true if you can partition the array into two subsets such that the sum of the elements in both subsets is equal or false otherwise.

 

Example 1:

Input: nums = [1,5,11,5]
Output: true
Explanation: The array can be partitioned as [1, 5, 5] and [11].
Example 2:

Input: nums = [1,2,3,5]
Output: false
Explanation: The array cannot be partitioned into equal sum subsets.
 

Constraints:

1 <= nums.length <= 200
1 <= nums[i] <= 100
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
1,690,072/3.4M
Acceptance Rate
50.2%
*/