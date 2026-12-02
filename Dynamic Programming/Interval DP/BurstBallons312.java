import java.util.*;
public class BurstBallons312{
    // static boolean visited[];
    // static Map<Long, Integer> dp;
    static int[][] dp;
    public static int maxCoins(int[] nums) {


        // return solve(0, nums.length-1, nums);
        // visited = new boolean[nums.length];
        // return burst1(0,visited, nums);
        // dp = new HashMap<>();
        // return burst(0L, nums);
        int[] arr = new int[nums.length+2];
        arr[0] = 1;
        arr[arr.length-1] = 1;
        dp = new int[arr.length+1][arr.length+1];

        for(int i =0; i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }
        for(int i=0; i<nums.length; i++ ){
            arr[i+1] = nums[i];
        }
        return solve(1, arr.length-2, arr);
    }
    // static int burst1(int n, boolean[] visited, int[] nums){
    //     if(n == nums.length){
    //         return 0;
    //     }
    //     int max = Integer.MIN_VALUE;
    //     for(int current = 0; current<nums.length; current++){
    //         if(!visited[current]){
    //             visited[current] = true;
    //             int take =nums[current];
    //             int left = 1, right =1;
    //             for(int l = current-1; l>=0; l--){
    //                 if(!visited[l]){
    //                     left = nums[l];
    //                     break;
    //                 }
    //             }

    //             for(int r = current+1; r<nums.length; r++){
    //                 if(!visited[r]){
    //                     right = nums[r];
    //                     break;
    //                 }
    //             }

    //             take = left*nums[current]*right;
    //             take += burst1(n+1, visited, nums);
    //             visited[current] = false;
    //             max =Math.max(max, take);
    //         }
    //     }

    //     return max;
    // }
    // static int burst(long mask, int[] nums){

    //     if(mask == (1L << nums.length) - 1){
    //         return 0;
    //     }

    //     if(dp.containsKey(mask)){
    //         return dp.get(mask);
    //     }

    //     int max = 0;

    //     for(int current = 0; current < nums.length; current++){

    //         // Already burst
    //         if((mask & (1L << current)) != 0){
    //             continue;
    //         }

    //         int left = 1;
    //         int right = 1;

    //         // Find nearest unburst balloon on left
    //         for(int l = current - 1; l >= 0; l--){
    //             if((mask & (1L << l)) == 0){
    //                 left = nums[l];
    //                 break;
    //             }
    //         }

    //         // Find nearest unburst balloon on right
    //         for(int r = current + 1; r < nums.length; r++){
    //             if((mask & (1L << r)) == 0){
    //                 right = nums[r];
    //                 break;
    //             }
    //         }

    //         int coins = left * nums[current] * right;

    //         long newMask = mask | (1L << current);

    //         int take = coins + burst(newMask, nums);

    //         max = Math.max(max, take);
    //     }

    //     dp.put(mask, max);

    //     return max;
    // }
    static int solve(int i, int j, int[] arr){
        // when no subproblem then return 0;
        // if i==j ==> we can get the coins as 1*arr[i]*j;
        if(i>j)return 0;
        if(dp[i][j]!= -1){
            return dp[i][j];
        }
        int max = Integer.MIN_VALUE;
        for(int k  = i; k<=j; k++){
            int left = solve(i,k-1, arr);
            int right = solve(k+1, j, arr);
            int cost = arr[i-1]*arr[k]*arr[j+1];
                        // since we will burst the last ballon then ==. 1* arr[last]*1;
                        // if two elements [a,b]  ===> 1* a*b or a*b*1;
                        // and these two for solving
            max = Math.max(max, cost + left + right);

        }
        return dp[i][j] =max;
    }
    public static void main(String[] args){
        int[] nums = new int[]{3, 1, 5, 8};
        int[] nums1 = new int[]{1, 5};
        System.out.println(maxCoins(nums)); //167
        System.out.println(maxCoins(nums1)); //10  

    }
}
/*
Exactly! This is the point where Interval DP starts to unfold. Let's trace what happens when the interval becomes smaller, especially when only 1 or 2 balloons remain, and what i-1 and j+1 actually represent.

We use the padded array:
\[
arr=[1,3,1,5,8,1]
\]

And call:
solve(1, 4, arr);


Our definition: solve(i,j) returns the maximum coins obtained by bursting every balloon in [i,j], while the balloons outside this interval remain alive.
1. What happens when only 1 balloon is left?
Consider:
solve(3, 3, arr);


Our array:
1
0
3
1
1
2
5
3
8
4
1
5

Only index 3 (value 5) remains to be burst in this interval.
Our loop:
for(int k = i; k <= j; k++)


Since i = j = 3, only one iteration occurs, k = 3.
left = solve(3, 2, arr);  // 0
right = solve(4, 3, arr); // 0


Both subproblems are empty, so they return 0.

Now the cost:
cost = arr[i-1] * arr[k] * arr[j+1];


Since i = j = k = 3:
\[
arr[2]\times arr[3]\times arr[4]
\]

\[
1\times5\times8=40
\]

solve(3,3) = 40

Notice: your recursion automatically handles the 1-balloon case. You don't need a special i == j condition!

2. What happens when 2 balloons are left?
Let's consider:
solve(2, 3, arr);


The interval contains:
1
0
3
1
1
2
5
3
8
4
1
5

We are solving the interval [2,3], containing values 1 and 5.
The outside boundaries are:
- arr[i-1] = arr[1] = 3
- arr[j+1] = arr[4] = 8
We have two choices for the last balloon.
Choice 1: Burst k = 2 (value 1) last
left = solve(2, 1, arr);  // 0
right = solve(3, 3, arr); // 40


Why does right return 40?

Because we first burst the balloon at index 3 (value 5), while the balloons at indices 2 and 4 (values 1 and 8) remain alive.
\[
1\times5\times8=40
\]

Then we burst balloon at index 2 last, whose surviving neighbors are index 1 and index 4.
\[
3\times1\times8=24
\]

Therefore:
\[
total=0+40+24=\boxed{64}
\]


Choice 2: Burst k = 3 (value 5) last
left = solve(2, 2, arr);  // 15
right = solve(4, 3, arr); // 0


The left subproblem contains only balloon 1 at index 2, so:
\[
arr[1]\times arr[2]\times arr[3]
\]

\[
3\times1\times5=15
\]

Now burst balloon 5 last. The boundaries are still arr[1] and arr[4]:
\[
3\times5\times8=120
\]

Therefore:
\[
total=15+0+120=\boxed{135}
\]

solve(2,3) = max(64,135) = 135


3. So what exactly are i-1 and j+1?
This is the most important part of the pattern.

When you call:
solve(i, j, arr)


You're saying:
I'm going to burst every balloon inside [i,j]. The balloons just outside this interval are assumed to remain alive while this subproblem is being solved.

Therefore, when k is the last balloon to burst inside [i,j], the balloons immediately surrounding it at that moment are:
- arr[i-1]
- arr[j+1]
Interval [i,j]
arr[i-1]
Outside
i ... k ... j
All burst before k
arr[j+1]
Outside

k is the last balloon to burst inside the interval.
*/