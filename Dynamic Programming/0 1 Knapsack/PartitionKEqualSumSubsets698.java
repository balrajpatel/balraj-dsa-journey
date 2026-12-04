import java.util.*;
public class PartitionKEqualSumSubsets698{
    static int[] buckets;
    public static boolean canPartitionKSubsets(int[] nums, int k) {
        Arrays.sort(nums);
        reverse(nums);
        buckets = new int[k];

        int sum = 0;
        for(int x: nums){
            sum +=x;
        }
        if(sum%k !=0)return false;
        int target = sum/k;

        // means even the single element is > target == putting into any bucket not possible;
        if(nums[0]>target){
            return false;
        }
        return solve(0, buckets,nums, target);
    }

    // function definition
    // can i assign elment from index to end into the buckets acc to given conditions
    static boolean solve(int index, int[] buckets, int[] nums, int target){
            if(index == nums.length){
                for(int x:buckets){
                    if( x!= target){
                        return false;
                    }
                }
                return true;
            }

            int curElement = nums[index];
            for(int i =0;i<buckets.length; i++){
                if(isValidPlacement(curElement, i, buckets, target)){
                    buckets[i] += nums[index];

                    if(solve(index+1, buckets, nums, target)){
                        return true;
                    }

                    buckets[i] -= nums[index];

                    // didn't understnd why??
                    if(buckets[i] ==0){
                        break;
                    }
                }
            }
            return false;
        


    }
    static boolean isValidPlacement(int curElement, int i, int[] buckets, int target){
        return curElement + buckets[i] <= target;
    }


    static void reverse(int[] nums){
        int i =0;
        int j = nums.length -1;
        while(i<j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }
    public static void main(String[] args){
        int[] nums = new int[]{4, 3, 2, 3, 5, 2, 1};
        int k = 4;
        int[] nums1 = new int[]{1, 2, 3, 4};
        int k1 = 3;
        System.out.println(canPartitionKSubsets(nums, k)); //true
        System.out.println(canPartitionKSubsets(nums1, k1)); //false

    }
}
/*
Given an integer array nums and an integer k, return true if it is possible to divide this array into k non-empty subsets whose sums are all equal.

 

Example 1:

Input: nums = [4,3,2,3,5,2,1], k = 4
Output: true
Explanation: It is possible to divide it into 4 subsets (5), (1, 4), (2,3), (2,3) with equal sums.
Example 2:

Input: nums = [1,2,3,4], k = 3
Output: false
 

Constraints:

1 <= k <= nums.length <= 16
1 <= nums[i] <= 104
The frequency of each element is in the range [1, 4].
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
367,746/942.6K
Acceptance Rate
39.0%
*/