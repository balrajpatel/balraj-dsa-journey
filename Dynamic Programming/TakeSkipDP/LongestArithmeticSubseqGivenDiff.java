import java.util.*;
public class LongestArithmeticSubseqGivenDiff{
    static int[] dp;
    static int[][] dp1;
    public static int longestSubsequence(int[] arr, int difference) {
        // int MAX = 0;
        // dp = new int[arr.length+1];
        // Arrays.fill(dp, -1);
        // for(int current  = 0; current<arr.length; current++){
        // MAX = Math.max(MAX, solve(current, arr, difference));
        // }
        // return MAX;


        // dp1 = new int[arr.length][ arr.length +1];
        // for(int i =0; i<dp1.length; i++){
        //     Arrays.fill(dp1[i], -1);
        // }
        // return solve1(0, -1, arr, difference);

        // it stores the element with the  longest length upto that element having all elements diff = difference;

        int result = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for(int x : arr){
            int prevElement = x - difference;

            // if prevelement was there ==> we get max lenght
            // if not means no exist ==> means no prev element with diff --> return 0;
            int lenTillPrevElement = map.getOrDefault(prevElement, 0);

            int currentLength = lenTillPrevElement + 1;

            map.put(x, currentLength);

            result = Math.max(result, currentLength);

        }
        return result;
    }
            // time complexity == O(n2)
    // static int solve(int current, int[] arr, int difference){
    //     if(current < 0){
    //         return 0;
    //     }
    //     if(dp[current] != -1)return dp[current];
    //     int ExtendSubsequence =0;
    //     for(int i =0; i<current; i++){
    //         if(arr[current] - arr[i] == difference){
    //             int extend =0;
    //             if(dp[i] != -1){
    //                 extend = 1 + dp[i];
    //                 ExtendSubsequence = Math.max( ExtendSubsequence, extend);
    //             }else{
    //                 extend = 1 + solve(i, arr, difference);
    //                 ExtendSubsequence = Math.max( ExtendSubsequence, extend);
    //             }
    //         }
    //     }

    //     int newSubsequence = 1;
    //     return dp[current] = Math.max(ExtendSubsequence, newSubsequence);
    // }
        // time complexity == O(n2)
    // static int solve1(int current, int prevSelIdx, int[] arr, int difference){
    //     if(current == arr.length){
    //         return 0;
    //     }
    //     if(dp1[current][prevSelIdx +1] != -1)return dp1[current][prevSelIdx +1];
    //     // take
    //     int take = 0;
    //     if(prevSelIdx == -1 || arr[current] - arr[prevSelIdx] == difference){
    //         take = 1 + solve1(current+1, current, arr, difference);
    //     }

    //     // skip
    //     int skip = solve1(current+1, prevSelIdx, arr, difference);
    //     return dp1[current][prevSelIdx +1] = Math.max(take, skip);
    // } 

    public static void main(String[] args){
        int[] arr = new int[]{1, 2, 3, 4};
        int difference = 1;
        int[] arr1 = new int[]{1, 3, 5, 7};
        int difference1 = 1;
        System.out.println(longestSubsequence(arr, difference));  //4
        System.out.println(longestSubsequence(arr1, difference1)); //1

    }

}
/*
Given an integer array arr and an integer difference, return the length of the longest subsequence in arr which is an arithmetic sequence such that the difference between adjacent elements in the subsequence equals difference.

A subsequence is a sequence that can be derived from arr by deleting some or no elements without changing the order of the remaining elements.

 

Example 1:

Input:
int[] arr = new int[]{1, 2, 3, 4};
int difference = 1;

Output: 4
Explanation: The longest arithmetic subsequence is [1,2,3,4].
Example 2:

Input:
int[] arr = new int[]{1, 3, 5, 7};
int difference = 1;

Output: 1
Explanation: The longest arithmetic subsequence is any single element.
Example 3:

Input:
int[] arr = new int[]{1, 5, 7, 8, 5, 3, 4, 2, 1};
int difference = -2;

Output: 4
Explanation: The longest arithmetic subsequence is [7,5,3,1].
 

Constraints:

1 <= arr.length <= 105
-104 <= arr[i], difference <= 104
 
Seen this question in a real interview before?
1/6
*/