import java.util.*;
public class SubarraysProductLessThenK713{
    public static int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1) return 0; // Fixes the out-of-bounds bug
        int i =0;
        int j =0;
        int product =1;
        int count =0;
        while(j<nums.length){
            product *= nums[j];
            if(product <k){
                count += j-i+1;
                j++;
            }else if(product >=k){
                while(product >=k)
                {
                    product = product/nums[i];
                    i++;
                }
                if(product <k){
                    count+= j-i+1;
                }
                j++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        int[] nums = new int[]{10, 5, 2, 6};
        int k = 100;
        int[] nums1 = new int[]{1, 2, 3};
        int k1 = 0;
        System.out.println(numSubarrayProductLessThanK(nums,k));
        System.out.println(numSubarrayProductLessThanK(nums1,k1));
    }
}
/*
You are given an array of integers nums and an integer k.

Return the number of contiguous subarrays where the product of all the elements in the subarray is strictly less than k.

 

Example 1:

Input: nums = [10,5,2,6], k = 100
Output: 8
Explanation: The 8 subarrays that have product less than 100 are:
[10], [5], [2], [6], [10, 5], [5, 2], [2, 6], [5, 2, 6]
Note that [10, 5, 2] is not included as the product of 100 is not strictly less than k.
Example 2:

Input: nums = [1,2,3], k = 0
Output: 0
 

Constraints:

1 <= nums.length <= 3 * 104
1 <= nums[i] <= 1000
0 <= k <= 106
 
Seen this question in a real interview before?
1/6
*/