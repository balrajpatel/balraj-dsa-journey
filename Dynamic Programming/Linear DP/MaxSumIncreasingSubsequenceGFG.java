import java.util.*;
public class MaxSumIncreasingSubsequenceGFG{
    static int[][] dp ;
    
    static int[] dpKadane;
    public static int maxSumIS(int arr[]) {
        // code here
        dp = new int[arr.length][arr.length+1];  // to avoid prSelIdx -1 Index error;
        for(int i =0;i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }
        // return solve(0, -1, arr);
        
        
        dpKadane = new int[arr.length];
        Arrays.fill(dpKadane, -1);
        
        int maxSum = 0; //  since all elements are positive;  
        for(int i =0; i< arr.length; i++){
            maxSum = Math.max(maxSum, solveKadane(i, arr));
        }

        return maxSum;
    }
    static int solve(int curIdx, int prSelIdx, int[] arr){
        if(curIdx == arr.length){
            return 0;
        }
        if(dp[curIdx][prSelIdx+1]!= -1)return dp[curIdx][prSelIdx+1];
        
        int takeS = 0;
        if(prSelIdx ==-1 || arr[prSelIdx] < arr[curIdx]){
            takeS =  arr[curIdx] +  solve(curIdx +1, curIdx, arr);
        }
        
        int skipS = 0;
        skipS =  solve(curIdx +1, prSelIdx, arr);
        
        return dp[curIdx][prSelIdx+1] = Math.max(takeS , skipS);
    }
    
    // Kadane Algorithm
    
    static int solveKadane(int current, int[] arr){
        if(current == 0){
            return dpKadane[0] = arr[0];  // since at current ==0; maxSum = arr[0];
        }
        if(dpKadane[current]!= -1){
            return dpKadane[current];
        }
        
        int maxSumExtend = 0;
        for(int j =0; j<current; j++){
            if(arr[j]< arr[current]){
                int maxSumBefore = solveKadane(j, arr);
                                                        // current element added;
                maxSumExtend = Math.max( maxSumExtend, maxSumBefore + arr[current]);
            }
            
            
        }
        
        
        int maxSumNew = arr[current];
        
        return dpKadane[current] = Math.max(maxSumNew, maxSumExtend);
    }
    public static void main(String[] args){
        int[] arr = {1, 101, 2,3, 100};
        System.out.println(maxSumIS(arr)); // 106
    }
}

/*
Max Sum Increasing Subsequence
Solved
Difficulty: MediumAccuracy: 40.02%Submissions: 229K+Points: 4Average Time: 25m
Given an array of positive integers arr[], find the maximum sum of a subsequence such that the elements of the subsequence form a strictly increasing sequence. In other words, among all strictly increasing subsequences of the array, return the one with the largest possible sum.

Examples:

Input: arr[] = [1, 101, 2, 3, 100]
Output: 106
Explanation: The maximum sum of an increasing sequence is obtained from [1, 2, 3, 100].
Input: arr[] = [4, 1, 2, 3]
Output: 6
Explanation: The maximum sum of an increasing sequence is obtained from [1, 2, 3].
Input: arr[] = [4, 1, 2, 4]
Output: 7
Explanation: The maximum sum of an increasing sequence is obtained from [1, 2, 4].
Constraints:

1 ≤ arr.size() ≤ 103
1 ≤ arr[i] ≤ 105
*/