import java.util.*;
public class MCMGeeks{
    static int[][] dp;
    static int matrixMultiplication(int arr[]) {
        // code here
        dp = new int[arr.length][arr.length];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(1, arr.length-1, arr);
        
    }
    // i and j represents the matrix ends, so matA = [i-1, i], matB = [j-1, j] with indices;
    
    static int solve(int i, int j, int[] arr){
        if(i>=j){
            return 0;
        }
        if(dp[i][j]!= -1)return dp[i][j];
        
        int min = Integer.MAX_VALUE;
        for(int k = i; k<j; k++){
            int left  = solve(i,k, arr);
            int right = solve(k+1,  j, arr);
            int cost = arr[i-1]*arr[k]*arr[j];
            min = Math.min(min, cost + left + right);
        }
        return dp[i][j] = min;
    }
    public static void main(String[] args){
        int[] arr = {2,1,3,4}, arr1 = {1,2,3,4,3};
        System.out.println(matrixMultiplication(arr)); //20
         System.out.println(matrixMultiplication(arr1)); //30
       
    }
}
/*
Matrix Chain Multiplication
Solved
Difficulty: HardAccuracy: 49.64%Submissions: 211K+Points: 8
Given an array arr[] which represents the dimensions of a sequence of matrices where the ith matrix has the dimensions (arr[i-1] x arr[i]) for i>=1, find the most efficient way to multiply these matrices together. The efficient way is the one that involves the least number of multiplications.

Examples:

Input: arr[] = [2, 1, 3, 4]
Output: 20
Explanation: There are 3 matrices of dimensions 2 × 1, 1 × 3, and 3 × 4, Let this 3 input matrices be M1, M2, and M3. There are two ways to multiply: ((M1 x M2) x M3) and (M1 x (M2 x M3)), note that the result of (M1 x M2) is a 2 x 3 matrix and result of (M2 x M3) is a 1 x 4 matrix. 
((M1 x M2) x M3)  requires (2 x 1 x 3) + (2 x 3 x 4) = 30 
(M1 x (M2 x M3))  requires (1 x 3 x 4) + (2 x 1 x 4) = 20. 
The minimum of these two is 20.
Input: arr[] = [1, 2, 3, 4, 3]
Output: 30
Explanation: There are 4 matrices of dimensions 1 × 2, 2 × 3, 3 × 4, 4 × 3. Let this 4 input matrices be M1, M2, M3 and M4. The minimum number of multiplications are obtained by ((M1 x M2) x M3) x M4). The minimum number is (1 x 2 x 3) + (1 x 3 x 4) + (1 x 4 x 3) = 30.
Input: arr[] = [3, 4]
Output: 0
Explanation: As there is only one matrix so, there is no cost of multiplication.
Constraints:

2 ≤ arr.size() ≤ 100
1 ≤ arr[i] ≤ 200
*/