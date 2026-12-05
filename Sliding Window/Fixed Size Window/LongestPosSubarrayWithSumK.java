import java.util.*;
public class LongestPosSubarrayWithSumK{
    	public static int getLongestSubarray(int []nums, int k) {
		// Write your code here.
		int max = 0;
		int i =0;
		int j =0;
		int sum = 0;
		while(j<nums.length){
				sum += nums[j];
			if(sum<k){
				j++;
			}else if(sum == k){
				max = Math.max(max, j-i+1);
				j++;
			}else if(sum >k){
				while(sum>k){
					sum -= nums[i];
					i++;
				}
				if(sum == k){
					max = Math.max(max, j-i+1);
				}
				j++; //its value added at the start;
			}
		}
		return max;
	}
    public static void main(String[] args) {

        // Test Case 1
        int[] nums1 = {1, 2, 1, 1, 1};
        int k1 = 3;

        System.out.println("Test Case 1: " +
            getLongestSubarray(nums1, k1)); // Output: 3

        // Test Case 2
        int[] nums2 = {2, 0, 0, 3};
        int k2 = 3;

        System.out.println("Test Case 2: " +
            getLongestSubarray(nums2, k2)); // Output: 3
    }
}