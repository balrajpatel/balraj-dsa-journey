import java.util.*;
public class CombinationIV377{
    static int dp[][];
    public static int combinationSum4(int[] nums, int target) {
        Arrays.sort(nums);
        dp = new int[nums.length][target+1];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(0,0, target, nums);
    }
    static int solve(int current, int cSum, int target, int[] nums){
        if(target == cSum)return 1;
        if(current >=nums.length){
            return 0;
        }
        if(dp[current][cSum] != -1)return dp[current][cSum];
        // since we can have (visisted) elements later to choose ; === 1 , 1 2, but 1,2, 1( 1 again choesen)
        // ====> at each surrent Index, we all choices ;
        int take = 0, skip =0;
        if(cSum + nums[current] <= target){
            take = solve(0, cSum + nums[current], target, nums);
        }
        skip = solve(current+1, cSum, target, nums);
        return dp[current][cSum] = take + skip;
    }
    public static void main(String[] args){
        int[] nums = new int[]{1, 2, 3};
        int target = 4;
        int[] nums1 = new int[]{9};
        int target1 = 3;

        System.out.println(combinationSum4(nums, target)); //7
        System.out.println(combinationSum4(nums1, target1)); //0

    }
}