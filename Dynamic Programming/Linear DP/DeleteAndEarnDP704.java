import java.util.*;
public class DeleteAndEarnDP704{
    static int[] dp;
    public static int deleteAndEarn(int[] nums) {

        // we sort the array so we don't have to look for before of current to delete elements
        // since elements are increasing
       Arrays.sort(nums);

       dp = new int[nums.length+1];
       Arrays.fill(dp, -1);
       return solve(0, nums);
       
    }
    static int solve(int current, int[] nums){
        if(current >= nums.length){
            return 0;
        }
        if(dp[current] != -1) return dp[current];
        int take = 0, skip =0;

        int nextSkip = current + 1;

        // if we delete the current element once ==> ele-1 and ele + 1 also deleted ( array reduced)
        // since we want to maximise the point(ie, after deletion we get)
        // ===> we can delete the current element duplicates ==> since we don't have ele-1 and ele+1
        // ==> as we already deleted them so ===> we only have to delete the current element duplicates  and we get points==> maximising the points
        
        int count = 1;
        while(nextSkip < nums.length && (nums[nextSkip] == nums[current])){
            count++;
            nextSkip++;
        }

        int nextTake = nextSkip;
        while(nextTake < nums.length && (nums[nextTake]== nums[current] + 1)){
            nextTake ++;
        }

        take = nums[current]*count + solve(nextTake, nums);
        skip = solve(nextSkip, nums);
        return dp[current] = Math.max(take, skip);
        
    }
     public static void main(String[] args){
        int[] nums = new int[]{3, 4, 2};
        int[] nums1 = new int[]{2, 2, 3, 3, 3, 4};
        System.out.println(deleteAndEarn(nums));      //6
        System.out.println(deleteAndEarn(nums1));   //9


    }
}