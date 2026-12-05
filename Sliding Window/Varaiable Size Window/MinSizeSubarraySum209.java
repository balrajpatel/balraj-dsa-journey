import java.util.*;
public class MinSizeSubarraySum209{
    public static int minSubArrayLen(int target, int[] nums) {
        int i =0;
        int j=0;

        int sum =0;
        int len =Integer.MAX_VALUE;
        while(j<nums.length){
            sum += nums[j];

            if( sum <target ){
                j++;
            }else if(sum >=target){
                while(sum>=target){
                     len = Math.min(j-i+1, len);
                    sum -= nums[i];
                    i++;
                }
                j++;
            }
        }

        return len == Integer.MAX_VALUE?0:len;

    }
    public static void main(String[] args){
        int target = 7;
        int[] nums = new int[]{2, 3, 1, 2, 4, 3};
        int target1 = 4;
        int[] nums1 = new int[]{1, 4, 4};
        System.out.println(minSubArrayLen(target, nums)); //2
        System.out.println(minSubArrayLen(target1, nums1)); //1

    }
}
/*
Given an array of positive integers nums and a positive integer target, return the minimal length of a subarray whose sum is greater than or equal to target. If there is no such subarray, return 0 instead.

 

Example 1:

Input:
int target = 7;
int[] nums = new int[]{2, 3, 1, 2, 4, 3};

Output: 2
Explanation: The subarray [4,3] has the minimal length under the problem constraint.
Example 2:

Input:
int target = 4;
int[] nums = new int[]{1, 4, 4};

Output: 1
Example 3:

Input:
int target = 11;
int[] nums = new int[]{1, 1, 1, 1, 1, 1, 1, 1};

Output: 0
 

Constraints:

1 <= target <= 109
1 <= nums.length <= 105
1 <= nums[i] <= 104
 

Follow up: If you have figured out the O(n) solution, try coding another solution of which the time complexity is O(n log(n)).
*/