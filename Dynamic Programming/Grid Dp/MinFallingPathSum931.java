import java.util.*;
public class MinFallingPathSum931{
    static int[][] dp;
    public static int minFallingPathSum(int[][] matrix) {
        int min = Integer.MAX_VALUE;


        dp = new int[matrix.length+1][matrix[0].length+1];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], Integer.MAX_VALUE);
        }
        
        for(int i =0; i<matrix[0].length; i++){
            min = Math.min(min, solve(0,i,matrix));
        }
        

        return min;
    }
    static int solve(int r, int c, int[][] matrix){
        if(r==matrix.length){
            return 0;
        }
        if(dp[r][c]!= Integer.MAX_VALUE)return dp[r][c]; 
        int clen = matrix[0].length;
        int s1 = Integer.MAX_VALUE, s2 = Integer.MAX_VALUE, s3 = Integer.MAX_VALUE;

        if(c+1 <clen){
            s1 = solve(r+1, c+1, matrix);
        }
        if(c-1>=0){
            s2 = solve(r+1, c-1, matrix);
        }
        if( c>=0 && c< clen){
            s3 = solve(r+1 , c, matrix);
        }

        return dp[r][c] = matrix[r][c] + Math.min(s1, Math.min(s2,s3));
        
    }
    public static void main(String[] args){
        int[][] matrix = new int[][]{{2, 1, 3}, {6, 5, 4}, {7, 8, 9}};
        int[][] matrix1 = new int[][]{{-19, 57}, {-40, -5}};
        System.out.println(minFallingPathSum(matrix)); //13
        System.out.println(minFallingPathSum(matrix1)); //-59
    }
}
/*
Given an n x n array of integers matrix, return the minimum sum of any falling path through matrix.

A falling path starts at any element in the first row and chooses the element in the next row that is either directly below or diagonally left/right. Specifically, the next element from position (row, col) will be (row + 1, col - 1), (row + 1, col), or (row + 1, col + 1).

 

Example 1:


Input: matrix = [[2,1,3],[6,5,4],[7,8,9]]
Output: 13
Explanation: There are two falling paths with a minimum sum as shown.
Example 2:


Input: matrix = [[-19,57],[-40,-5]]
Output: -59
Explanation: The falling path with a minimum sum is shown.
 

Constraints:

n == matrix.length == matrix[i].length
1 <= n <= 100
-100 <= matrix[i][j] <= 100
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
710,945/1.2M
Acceptance Rate
60.8%
*/