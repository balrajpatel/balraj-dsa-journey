import java.util.*;
public class SubarraysWithKDifferentIntegers992{
    public static int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k-1);
        
    }

    static int atMost(int[] nums, int k){
        int i =0;
        int j =0;
        int count =0;
        Map<Integer, Integer> map = new HashMap<>();
        while(j<nums.length){
            map.put(nums[j], map.getOrDefault(nums[j],0)+1);

            if(map.size()<=k){
                count+= (j-i+1);
                j++;
            }else if(map.size()>k){
                while(map.size()>k){
                    if(map.containsKey(nums[i])){
                        map.put(nums[i], map.get(nums[i])-1);
                        if(map.get(nums[i])==0){
                            map.remove(nums[i]);
                        }
                    }
                    i++;
                }
                if(map.size()<=k){
                    count += j-i+1;
                }
                j++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        int[] nums = new int[]{1, 2, 1, 2, 3};
        int k = 2;
        int[] nums1 = new int[]{1, 2, 1, 3, 4};
        int k1 = 3;
        System.out.println(subarraysWithKDistinct(nums,k));  //7
        System.out.println(subarraysWithKDistinct(nums1,k1));  //3

    }
}
/*
Given an integer array nums and an integer k, return the number of good subarrays of nums.

A good array is an array where the number of different integers in that array is exactly k.

For example, [1,2,3,1,2] has 3 different integers: 1, 2, and 3.
A subarray is a contiguous part of an array.

 

Example 1:

Input: nums = [1,2,1,2,3], k = 2
Output: 7
Explanation: Subarrays formed with exactly 2 different integers: [1,2], [2,1], [1,2], [2,3], [1,2,1], [2,1,2], [1,2,1,2]
Example 2:

Input: nums = [1,2,1,3,4], k = 3
Output: 3
Explanation: Subarrays formed with exactly 3 different integers: [1,2,1,3], [2,1,3], [1,3,4].
 

Constraints:

1 <= nums.length <= 2 * 104
1 <= nums[i], k <= nums.length
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
473,113/682.7K
Acceptance Rate
69.3%

*/