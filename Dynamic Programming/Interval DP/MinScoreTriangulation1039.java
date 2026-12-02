import java.util.*;
public class MinScoreTriangulation1039{
    static int[][] dp;
    public static int minScoreTriangulation(int[] values) {
        
        dp = new int[values.length][values.length];
        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(0, values.length-1, values);
    }

    static int solve(int i , int j, int[] values){
        // think we have to form a traingle;

        // if length is <=2 return 0;
        if(j-i +1 <=2){
            return 0;
        }
        if(dp[i][j] != -1)return dp[i][j];
        int min = Integer.MAX_VALUE;
        for(int k = i+1; k<j; k++){
            int left = solve(i,k, values);
            int right = solve(k,j, values);
            int cost = values[i]*values[k]*values[j];
            // when len == 3; ===> left, right will give ==0 (since len<2) and 
            // cost = single traingle cost indirectly this solve the problem;
            min = Math.min(min, cost + left + right);
        }


        return dp[i][j] = min;
    }
    public static void main(String[] args){
        int[] values = new int[]{1, 3, 1, 4, 1, 5};
        int[] values1 = new int[]{3, 7, 4, 5};
        System.out.println(minScoreTriangulation(values)); // 13
        System.out.println(minScoreTriangulation(values1)); // 144

    }
}
/*
You have a convex n-sided polygon where each vertex has an integer value. You are given an integer array values where values[i] is the value of the ith vertex in clockwise order.

Polygon triangulation is a process where you divide a polygon into a set of triangles and the vertices of each triangle must also be vertices of the original polygon. Note that no other shapes other than triangles are allowed in the division. This process will result in n - 2 triangles.

You will triangulate the polygon. For each triangle, the weight of that triangle is the product of the values at its vertices. The total score of the triangulation is the sum of these weights over all n - 2 triangles.

Return the minimum possible score that you can achieve with some triangulation of the polygon.

 

Example 1:



Input: values = [1,2,3]

Output: 6

Explanation: The polygon is already triangulated, and the score of the only triangle is 6.

Example 2:



Input: values = [3,7,4,5]

Output: 144

Explanation: There are two triangulations, with possible scores: 3*7*5 + 4*5*7 = 245, or 3*4*5 + 3*4*7 = 144.
The minimum score is 144.

Example 3:

​​​​​​​

Input: values = [1,3,1,4,1,5]

Output: 13

Explanation: The minimum score triangulation is 1*1*3 + 1*1*4 + 1*1*5 + 1*1*1 = 13.

 

Constraints:

n == values.length
3 <= n <= 50
1 <= values[i] <= 100
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
148,537/219.1K
Acceptance Rate
67.8%
*/