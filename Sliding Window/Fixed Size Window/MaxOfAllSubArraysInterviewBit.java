import java.util.*;
public class MaxOfAllSubArraysInterviewBit{
     public static  ArrayList<Integer> slidingMaximum(final List<Integer> A, int B) {
        
        List<Integer> temp = new ArrayList<>();
        
        
        ArrayList<Integer> ans = new ArrayList<>();
        int i =0;
        int j =0;
        while(j<A.size()){
            
            
            // temp will contains elements max for the current window and all its smallter to the right // (since smaller right can become 
            // max of future windows when max of current window removed in upcomding window)
            // all elements smaller then max for curent window === dont' store // since neverr needed
            while(!temp.isEmpty() && temp.get(temp.size()-1) < A.get(j)){
                temp.remove(temp.size()-1);
            }
            temp.add(A.get(j));
            
            
            if(j-i+1 <B){
                j++;
            }else if(j-i +1 == B){
                ans.add(temp.get(0));
                
                // if max was from start of window remove it;
                if(temp.get(0) == A.get(i)){
                    temp.remove(0);
                }
                
                i++;
                j++;
            }
        }
        return ans;
    }
    public static void main(String[] args){
        final List<Integer> A = new ArrayList<>(List.of(1, 3, -1, -3, 5, 3, 6, 7));        int B = 3;
        System.out.println(slidingMaximum(A, B).toString()); //    [3, 3, 5, 5, 6, 7]
    }
}

/*
Sliding Window Maximum
Programming
Stacks And Queues
medium
37.9% Success

687

7

Bookmark
Asked In:
Given an array of integers A.  There is a sliding window of size B which 

is moving from the very left of the array to the very right. 

You can only see the w numbers in the window. Each time the sliding window moves 

rightwards by one position. You have to find the maximum for each window. 

The following example will give you more clarity.

The array A is [1 3 -1 -3 5 3 6 7], and B is 3.

Window position	Max
———————————-	————————-
[1  3  -1] -3  5  3  6  7	3
1 [3  -1  -3] 5  3  6  7	3
1  3 [-1  -3  5] 3  6  7	5
1  3  -1 [-3  5  3] 6  7	5
1  3  -1  -3 [5  3  6] 7	6
1  3  -1  -3  5 [3  6  7]	7
Return an array C, where C[i] is the maximum value of from A[i] to A[i+B-1].

Note: If B > length of the array, return 1 element with the max of the array.




Input Format

The first argument given is the integer array A.
The second argument given is the integer B.
Output Format

Return an array C, where C[i] is the maximum value of from A[i] to A[i+B-1]
For Example

Input 1:
    A = [1, 3, -1, -3, 5, 3, 6, 7]
    B = 3
Output 1:
    C = [3, 3, 5, 5, 6, 7]
    */ 