import java.util.*;
public class AllSubarraysOfSizeGreaterKAndGreaterThenThreshold1343{
     public static int numOfSubarrays(int[] arr, int k, int threshold) {
         
         int i =0;
         int j =0;
         int sum = 0;
         int count =0;
         while(j < arr.length){
            sum += arr[j];
            if(j-i+1 <k){
                j++;
            }else if(j-i+1 == k){
                if( sum/k >= threshold){
                    count++;
                }
                sum -= arr[i];
                i++;
                j++;
            }
         }
         return count;
    }
    public static void main(String[] args){
        int[] arr = new int[]{2, 2, 2, 2, 5, 5, 5, 8};
        int k = 3;
        int threshold = 4;
        int[] arr1 = new int[]{11, 13, 17, 23, 29, 31, 7, 5, 2, 3};
        int k1 = 3;
        int threshold1 = 5;
        System.out.println(numOfSubarrays(arr, k, threshold)); //3
        System.out.println(numOfSubarrays(arr1, k1, threshold1)); //6

    }
}