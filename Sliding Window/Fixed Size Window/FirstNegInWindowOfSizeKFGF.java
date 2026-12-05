import java.util.*;
public class FirstNegInWindowOfSizeKFGF{
    static List<Integer> firstNegInt(int arr[], int k) {
        // code here
        List<Integer> ans = new ArrayList<>();
        List<Integer> neg = new ArrayList<>();
        int i =0;
        int j = 0;
        while(j<arr.length){
            
            //calcuations  // means what the window to be solved
            if(arr[j]<0){
                neg.add(arr[j]);
            }
            
            if( j-i+1 <k){
                j++;
                
            }else if(j-i+1 ==k){
                
                if(neg.isEmpty()){
                    ans.add(0);
                }else {
                    ans.add(neg.get(0));
                    
                    //  if 1st element of window was neg ==> we have to remove for the next window
                    if(arr[i] == neg.get(0)){
                        neg.remove(0);
                    }
                }
                
                i++;
                j++;
                
            }
        }
        return ans;
    }
    public static void main(String[] args){
        int[] arr = {-8, 2, 3, -6, 10};
        int k =2;
        int[] arr1 = {12, -1, -7, 8, -15, 30, 16, 28};
        int k1 = 3;
        System.out.println(firstNegInt(arr, k).toString()); //[-8, 0, -6, -6]
        // [-1, -1, -7, -15, -15, 0]
        System.out.println(firstNegInt(arr1, k1).toString());

    }
}