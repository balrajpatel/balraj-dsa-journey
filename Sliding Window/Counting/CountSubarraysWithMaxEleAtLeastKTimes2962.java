import java.util.*;
public class CountSubarraysWithMaxEleAtLeastKTimes2962{
     public static long countSubarrays(int[] nums, int k) {
        int n = nums.length;
        int i = 0;
        int j =0;
        int maxCount =0;
        long count =0;
        int max =0;
        for(int x: nums){
            max =Math.max(max, x);
        }
        while(j<nums.length){
           if(max == nums[j]){
            maxCount++;
           }
           if(maxCount <k){
            j++;
           }
           if(maxCount >=k){
            //count = n-j;   // since subarray [i,j] is valid at adding elements in it 
            // will also be valid(since they will only increase the condn, not decrease) so all subarrays upto end also valid;
                while(maxCount >=k){
                    count += n-j;
                    if(nums[i]==max){
                        maxCount--;
                    }
                    i++;
                }
                if(maxCount==k){
                    count += n-j;
                }
                j++;  
           }
        }
        return count;
    }
    public static void main(String[] args){
    int[] nums = new int[]{1, 3, 2, 3, 3};
    int k = 2;
    int[] nums1 = new int[]{1, 4, 2, 1};
    int k1 = 3;
    System.out.println(countSubarrays(nums,k)); //6
    System.out.println(countSubarrays(nums1,k1)); //0

    }
}
/*
You are given an integer array nums and a positive integer k.

Return the number of subarrays where the maximum element of nums appears at least k times in that subarray.

A subarray is a contiguous sequence of elements within an array.

 

Example 1:

Input: nums = [1,3,2,3,3], k = 2
Output: 6
Explanation: The subarrays that contain the element 3 at least 2 times are: [1,3,2,3], [1,3,2,3,3], [3,2,3], [3,2,3,3], [2,3,3] and [3,3].
Example 2:

Input: nums = [1,4,2,1], k = 3
Output: 0
Explanation: No subarray contains the element 4 at least 3 times.
 

Constraints:

1 <= nums.length <= 105
1 <= nums[i] <= 106
1 <= k <= 105
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
268,641/431K
Acceptance Rate
62.3%
*/