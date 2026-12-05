import java.util.*;
public class MaxConsecutiveOnesWithAtmostKFlips1004{
    public static int longestOnes(int[] nums, int k) {
        int i =0;
        int j =0;
        int flips = 0;
        int max =0;
        while(j<nums.length){
            if(nums[j] == 0){
                flips++;
            }

            if(flips <=k){
                max = Math.max(max, j-i+1);
                j++;
            }else if(flips >k){
                while( flips > k){
                    if(nums[i] == 0){
                        flips--;
                    }
                    i++;
                }
                j++;
            }
        }
        return max; 
    }
    public static void main(String[] args){
        int[] nums = new int[]{1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0};
        int k = 2;
        int[] nums1 = new int[]{0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1};
        int k1 = 3;
        System.out.println(longestOnes(nums,k));
        System.out.println(longestOnes(nums1,k1));


    }
}
/*
Given a binary array nums and an integer k, return the maximum number of consecutive 1's in the array if you can flip at most k 0's.

 

Example 1:

Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
Output: 6
Explanation: [1,1,1,0,0,1,1,1,1,1,1]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
Example 2:

Input: nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
Output: 10
Explanation: [0,0,1,1,1,1,1,1,1,1,1,1,0,0,0,1,1,1,1]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
 

Constraints:

1 <= nums.length <= 105
nums[i] is either 0 or 1.
0 <= k <= nums.length
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
1,669,903/2.4M
Acceptance Rate
68.7%
*/