import java.util.*;
public class MaxAvgSubarray61{
    public static double findMaxAverage(int[] nums, int k) {
        
        int i=0;
        int j =0;
        double avg =  Double.NEGATIVE_INFINITY;;
        double sum = 0D;
        while(j<nums.length){
            sum += (double)nums[j];
            if(j-i+1 <k){
                j++;
            }else if(j-i+1 == k){
                avg= Math.max((sum)/(k), avg);
                sum -= nums[i];
                j++;
                i++;
            }
        }
        return avg;
    }
    public static void main(String[] args){
        int[] nums = new int[]{1, 12, -5, -6, 50, 3};
        int k = 4;
        int[] nums1 = new int[]{5};
        int k1 = 1;
        System.out.println(findMaxAverage(nums, k));  //12.75
        System.out.println(findMaxAverage(nums1, k1)); //5.0

    }
}