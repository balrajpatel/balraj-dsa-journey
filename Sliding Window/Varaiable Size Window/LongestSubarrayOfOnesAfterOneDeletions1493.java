import java.util.*;
public class LongestSubarrayOfOnesAfterOneDeletions1493{
    public static int longestSubarray(int[] nums) {
        int i =0;
        int j=0;
        int max = 0;
        int deletions=0;
        int l =0;
        while(j<nums.length){
            if(nums[j]==0){
                deletions++;
            }
            if(deletions <= 1){
                max = Math.max(max, j-i); // not +1 since 1 decrese for 1 deletion;
                j++;
            }else if(deletions >1){
                while(deletions >1){
                    if(nums[i]==0){
                        deletions--;
                    }
                    i++;
                }

                j++;
            }
        }
        return max;
    }
    public static void main(String[] args){
        int[] nums = new int[]{1, 1, 0, 1};
        int[] nums1 = new int[]{0, 1, 1, 1, 0, 1, 1, 0, 1};
        System.out.println(longestSubarray(nums));
        System.out.println(longestSubarray(nums1));
       
    }
}
/*
You are given a binary array nums, you should delete one element from it.

Return the size of the longest non-empty subarray containing only 1's in the resulting array. Return 0 if there is no such subarray.

 

Example 1:

Input: nums = [1,1,0,1]
Output: 3
Explanation: After deleting the number in position 2, [1,1,1] contains 3 numbers with value of 1's.
Example 2:

Input: nums = [0,1,1,1,0,1,1,0,1]
Output: 5
Explanation: After deleting the number in position 4, [0,1,1,1,1,1,0,1] longest subarray with value of 1's is [1,1,1,1,1].
Example 3:

Input: nums = [1,1,1]
Output: 2
Explanation: You must delete one element.
 

Constraints:

1 <= nums.length <= 105
nums[i] is either 0 or 1.
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
715,936/998.3K
Acceptance Rate
71.7%
*/