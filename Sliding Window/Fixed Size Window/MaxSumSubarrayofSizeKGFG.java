import java.util.*;
public class MaxSumSubarrayofSizeKGFG{
    public static int maxSubarraySum(int[] arr, int k) {
        // Code here
        return solve(arr, k);
        
    }
    static int solve(int[] arr, int k){
        
        int i =0;
        int j =0;
        int sum= 0;
        int max = Integer.MIN_VALUE;
        
        //approach
        //1st create a window of size k  (===> increase j when len == k);
        // then maintain size ==k ---> increase both i and j also remove ar[i] and ar[j] (already start of loop);
        while(j<arr.length){
            sum = sum + arr[j];
            
            if(j-i+1 <k){
                j++;
            }else if( j-i+1 ==k){
                
                max = Math.max(sum, max);
                sum = sum- arr[i];
                // sum = sum + arr[j] // already in start of loop;
                i++;
                j++;
            }
        }
        return max;
    }
    public static void main(String[] args){
        int arr[] = {100, 200, 300, 400}; int k =2;

        int[] arr1 = {1,4,2, 10, 23, 3, 1, 0, 20}; int k1 = 4;

        System.out.println(maxSubarraySum(arr, k)); //700
        System.out.println(maxSubarraySum(arr1, k1)); //39

    }
}