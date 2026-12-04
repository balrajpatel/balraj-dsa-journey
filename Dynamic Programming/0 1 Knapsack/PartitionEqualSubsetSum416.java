import java.util.*;
public class PartitionEqualSubsetSum416{
    static Boolean dp[][];

    public static boolean canPartition(int[] nums) {
        int sum = 0;
        for(int x:nums){
            sum +=x;
        }

        if(sum%2!=0)return false;
        int target = sum/2;

        dp = new Boolean[nums.length+1][target+1];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], null);
        }
        return solve(0, 0, target, nums);

    }

    static boolean solve(int current, int curSum, int target, int[] nums) {
        if(curSum == target){
            return true;
        }
        if(current == nums.length){
            if(curSum==target)return true;
            return false;
        }
        if(dp[current][curSum] != null)return dp[current][curSum];
        boolean take = false, skip = false;

        if(curSum + nums[current] <= target){
            take = solve(current +1, curSum + nums[current], target, nums);
        }

        skip = solve(current+1, curSum, target, nums);
        return dp[current][curSum] = take || skip;
    }
    public static void main(String[] args){
        int[] nums = new int[]{1, 5, 11, 5};
        int[] nums1 = new int[]{1, 2, 3, 5};
        System.out.println(canPartition(nums));  // true
        System.out.println(canPartition(nums1)); // false

    }
}
/*
Given an integer array nums, return true if you can partition the array into two subsets such that the sum of the elements in both subsets is equal or false otherwise.

 

Example 1:

Input:
int[] nums = new int[]{1, 5, 11, 5};

Output: true
Explanation: The array can be partitioned as [1, 5, 5] and [11].
Example 2:

Input:
int[] nums = new int[]{1, 2, 3, 5};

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
1,691,888/3.4M
Acceptance Rate
50.2%
*/