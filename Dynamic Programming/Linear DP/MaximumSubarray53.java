import java.util.*;
public class MaximumSubarray53{
    static int[] dp;
    static boolean[] visited;
    static int MAX;
    public static int maxSubArray(int[] nums) {
        MAX = Integer.MIN_VALUE;
        dp = new int[nums.length+1];
        visited = new boolean[nums.length+1];
        int max1 = MAX;

        for(int i =0; i<nums.length; i++){
            max1 = Math.max(max1, solve(i, nums));
        }
        return max1;  // both works...
        //return MAX;
    }


    // this gives the max subarray sum ending at i;
    static int solve(int current, int[] nums){
        if(current==0){
            return MAX = Math.max(MAX, nums[0]);
        }

        if(visited[current])return dp[current];


        // here we extend the best subarray ending at i-1 to i
        // herer we call cur -1 ==> every index visited == at each index we compared MAX
        int extend = nums[current] + solve(current-1, nums);

        // we start new subarray
        int newSubArray = nums[current];

        // max of both we take;
        dp[current] = Math.max(extend,newSubArray);
        visited[current] = true;

        // here we compare all best subarrays ending at each index; 
        MAX = Math.max(MAX, dp[current]);
        return dp[current];
    }
    public static void main(String[] args){
        int[] nums = new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}; //6
        int[] nums1 = new int[]{5, 4, -1, 7, 8}; //23

        System.out.println(maxSubArray(nums));
        System.out.println(maxSubArray(nums1));

    }
}