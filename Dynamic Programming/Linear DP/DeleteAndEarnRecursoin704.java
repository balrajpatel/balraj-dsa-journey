import java.util.*;
public class DeleteAndEarnRecursoin704{
    public static int deleteAndEarn(int[] nums) {

        // we sort the array so we don't have to look for before of current to delete elements
        // since elements are increasing
       Arrays.sort(nums);
       return solve(0, nums);
       
    }
    static int solve(int current, int[] nums){
        if(current >= nums.length){
            return 0;
        }
        int take = 0, skip =0;

        int nextSkip = current + 1;

        // if we delete the current element once ==> ele-1 and ele + 1 also deleted ( array reduced)
        // since we want to maximise the point(ie, after deletion we get)
        // ===> we can delete the current element duplicates ==> since we don't have ele-1 and ele+1
        // ==> as we already deleted them so ===> we only have to delete the current element duplicates  and we get points==> maximising the points
        

        //// those elements which have no ele-1, ele +1 we safely delte them since (no subsequent deletion not requied) 


        / [1 1 3 3 3 3 4]
        // might think if start from 3 delete all three , then how we'll delete 1
        // but we delete 1 1st as it has no ele+1 so (no subsequent deletions) == no lead to deletoin of 3
        // then  we delete 3 ===> we get both 1 1, 3, 3,3, deletions points
        int count = 1;
        while(nextSkip < nums.length && (nums[nextSkip] == nums[current])){
            count++;
            nextSkip++;
        }

        int nextTake = nextSkip;
        while(nextTake < nums.length && (nums[nextTake]== nums[current] + 1)){
            nextTake ++;
        }

        take = nums[current]*count + solve(nextTake, nums);
        skip = solve(nextSkip, nums);
        return Math.max(take, skip);
        
    }
    public static void main(String[] args){
        int[] nums = new int[]{3, 4, 2};
        int[] nums1 = new int[]{2, 2, 3, 3, 3, 4};
        System.out.println(deleteAndEarn(nums));      //6
        System.out.println(deleteAndEarn(nums1));   //9


    }
}
/*
You are given an integer array nums. You want to maximize the number of points you get by performing the following operation any number of times:

Pick any nums[i] and delete it to earn nums[i] points. Afterwards, you must delete every element equal to nums[i] - 1 and every element equal to nums[i] + 1.
Return the maximum number of points you can earn by applying the above operation some number of times.

 

Example 1:

Input: nums = [3,4,2]
Output: 6
Explanation: You can perform the following operations:
- Delete 4 to earn 4 points. Consequently, 3 is also deleted. nums = [2].
- Delete 2 to earn 2 points. nums = [].
You earn a total of 6 points.
Example 2:

Input: nums = [2,2,3,3,3,4]
Output: 9
Explanation: You can perform the following operations:
- Delete a 3 to earn 3 points. All 2's and 4's are also deleted. nums = [3,3].
- Delete a 3 again to earn 3 points. nums = [3].
- Delete a 3 once more to earn 3 points. nums = [].
You earn a total of 9 points.
 

Constraints:

1 <= nums.length <= 2 * 104
1 <= nums[i] <= 104
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
484,090/839.1K
Acceptance Rate
57.7%
*/