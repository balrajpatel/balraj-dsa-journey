import java.util.*;
public class LongestIncreasingSubsequeneTakeSkip300{
    static int[][] dp;
    public static int lengthOfLIS(int[] nums) {
        dp = new int[nums.length+1][nums.length+1];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(0, -1, nums);
    }

    // Wrong approach since i am comparing the current element with the current-1 index element
    // but i have to compare it with the previous selected element so i've to keep track of previous
    // selected element also;
    static int solve2(int current, int[] nums){
        if(current== nums.length){
            return 0;
                                                        
        }

        int countT =0;
        if(current-1>=0){
            if(nums[current] > nums[current-1]){
                countT = countT +  1 + solve2(current+1, nums);
            }
        }else {
            countT = countT + 1 + solve2(current +1, nums);
        }

        int countS =0;
        countS = solve2(current+1, nums);
        return Math.max(countT, countS);
    }

    

    // recursive solution correct but to convert it into DP, two var changing
    // currentIndex, prevElemet, so 2DP ===> instead of prevElement we'll use
    // preSelectedindex ===> this gives natural 2D DP;

    // this appraoch will be good for printing all increasing subsequences;
    static int solve1(int currentIndex, int prevElement, int[] nums){
        if(currentIndex == nums.length){
            return 0;
        }

        int take = 0;
        if(currentIndex >0){
            if(nums[currentIndex] > prevElement){
                take = take + 1 + solve1(currentIndex+1, nums[currentIndex], nums);
            }

            // this else for the 0th index element always select;
        }else{
                take = take + 1 + solve1(currentIndex+1, nums[currentIndex], nums);
        }

        int skip = 0;
        skip = skip + solve1(currentIndex + 1, prevElement, nums);
        return Math.max(take, skip);

    }


    static int solve(int curIndex, int prevSelIndex, int[] nums){
        if(curIndex == nums.length){
            return 0;
        }


        // we choose prevSelIndex +1 not prevSelIndex as we don't we -1 error 
         // since we passed -1 
        if(dp[curIndex][prevSelIndex + 1] != -1){
            return dp[curIndex][prevSelIndex +1 ];
        }

        int take = 0;

        //prevSelIndex == -1 ===> nothing selecting ==> select directly without comparing with prev

        if(prevSelIndex== -1 || nums[curIndex] > nums[prevSelIndex]){
            take = take + 1 + solve(curIndex + 1, curIndex, nums);
        }


        int skip = 0;

        // if prevSelIndex == -1  ==> either recursion can go deeper with -1 as prev (with skip always choose)
        // or will take at each element as selected index in take and will start;

        skip = solve(curIndex +1, prevSelIndex, nums);
        return dp[curIndex][prevSelIndex+1] = Math.max(take, skip);
    }
    public static void main(String[] args){
        int[] nums = new int[]{10, 9, 2, 5, 3, 7, 101, 18}; //4
        int[] nums1 = new int[]{7, 7, 7, 7, 7, 7, 7};   //1
        System.out.println(lengthOfLIS(nums));
        System.out.println(lengthOfLIS(nums1));
    }
}