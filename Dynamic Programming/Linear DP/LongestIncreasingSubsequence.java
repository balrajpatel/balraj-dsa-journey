import java.util.*;
public class LongestIncreasingSubsequence{
    static int[] dp;

    static int MAX;
    public static int lengthOfLIS(int[] nums) {
        MAX = 1;
        dp = new int[nums.length+1];
        Arrays.fill(dp, -1);
        for(int i =0; i< nums.length; i++){
            MAX = Math.max(MAX, solve(i,nums));
        }
        return MAX;
    }
    // static int solve(int current, int[] nums){
    //     if(current ==0){
    //         MAX = Math.max(MAX, 1);
    //         return 1;
    //     }


    //     int extend = 0;
    //     for(int j = 0; j<current; j++){

    //         // here i selectively visited the previous index
    //         // we are not sure that we visted every index
    //         // so MAX won't work here as we are not sure that it visits every index;
    //         if(nums[j] < nums[current]){
    //             // here we find out all prevSeq lengths in which nums[cur] can be added

    //             int prevSequence = solve(j, nums);

    //             // here we select the max prevSubSequence;
    //             extend = Math.max(prevSequence + 1, extend);
    //         }
    //     }

    //     int newSubsequence = 1;
    //     int ans = Math.max(extend, newSubsequence);
    //     MAX = Math.max(MAX, ans);
    //     return ans;

    // }

    static int solve(int current, int[] nums){
        if(current == 0){
            return 1;
        }
        if(dp[current]!=-1)return dp[current];
        int extend = 0;
        for(int j =0; j<current; j++){
            if(nums[j]< nums[current]){
                int prevSubLen = solve(j, nums);
                extend = Math.max(prevSubLen + 1, extend);
            }
        }

        int newSub = 1;
        return dp[current] = Math.max(newSub, extend);
        
    }

    public static void main(String[] args){
        int[] nums = new int[]{10, 9, 2, 5, 3, 7, 101, 18}; //4
        int[] nums1 = new int[]{7, 7, 7, 7, 7, 7, 7};   //1
        System.out.println(lengthOfLIS(nums));
        System.out.println(lengthOfLIS(nums1));
    }
}