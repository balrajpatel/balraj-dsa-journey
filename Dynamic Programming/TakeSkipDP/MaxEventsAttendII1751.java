import java.util.*;
public class MaxEventsAttendII1751{
    static int[][][] dp;
    static int[][] dp1;
    public static int maxValue(int[][] events, int k) {
        // sort it
        Arrays.sort(events, (a,b) -> { return Integer.compare(a[0], b[0]);});
        // dp = new int[events.length][events.length+1][k+1];
        // for(int i =0; i<dp.length; i++){
        //     for(int j =0; j<dp[i].length; j++){
        //         Arrays.fill(dp[i][j], -1);
        //     }
        // }
        // return solve(0, -1, 0, k, events);

        dp1 = new int[events.length][k];
        for(int i =0; i<dp1.length; i++){
            Arrays.fill(dp1[i], -1);
        }
        return max(0, 0, k, events);
    }

    // correctly working // but memory limit exceeded, ==> need to optimise it ===> use binary search;
    static int solve(int current, int prevSelIdx, int attended, int k, int[][] events){
        if(k==attended){
            return 0;
        }
        if(current == events.length){
            return 0;
        }
        if(dp[current][prevSelIdx+1][attended] != -1)return dp[current][prevSelIdx+1][attended];
        int take = 0, skip = 0;
        if(prevSelIdx == -1 || events[current][0] > events[prevSelIdx][1]){
            take = events[current][2] + solve(current+1, current, attended+1, k, events);
        }
        skip = solve(current+1, prevSelIdx, attended, k, events);
        return dp[current][prevSelIdx+1][attended] = Math.max(take, skip);

    }


    static int max(int current, int attended, int k, int[][] events){
        if(k== attended){
            return 0;
        }
        if(current >= events.length){
            return 0;
        }
        if(dp1[current][attended] != -1)return dp1[current][attended];
        int take =0, skip =0;
        int next = findNext(current, events);
        take = events[current][2] + max(next, attended+1, k, events);

        skip = max(current+1, attended, k, events);

        return dp1[current][attended] = Math.max(take, skip);

    }

    static int findNext(int current, int[][] events){
        int currEnd = events[current][1];
        int low = current+1;
        int high = events.length-1;
        int ans = events.length; // if no next found ===> we return eevents.length such that max directly goes to base condn;

        while(low <= high){
            int mid = low + (high - low)/2;
            if(events[mid][0] > currEnd){
                ans = mid;
                high = mid-1;
            }else {
                low = mid+1;
            }
        }

        return ans;
    }
    public static void main(String[] args){
        int[][] events = new int[][]{{1, 2, 4}, {3, 4, 3}, {2, 3, 1}};
        int k = 2;
        int[][] events1 = new int[][]{{1, 2, 4}, {3, 4, 3}, {2, 3, 10}};
        int k1 = 2;
        System.out.println(maxValue(events, k)); // 7
        System.out.println(maxValue(events1, k1)); //10

    }
}
/*
You are given an array of events where events[i] = [startDayi, endDayi, valuei]. The ith event starts at startDayi and ends at endDayi, and if you attend this event, you will receive a value of valuei. You are also given an integer k which represents the maximum number of events you can attend.

You can only attend one event at a time. If you choose to attend an event, you must attend the entire event. Note that the end day is inclusive: that is, you cannot attend two events where one of them starts and the other ends on the same day.

Return the maximum sum of values that you can receive by attending events.

 

Example 1:



Input: events = [[1,2,4],[3,4,3],[2,3,1]], k = 2
Output: 7
Explanation: Choose the green events, 0 and 1 (0-indexed) for a total value of 4 + 3 = 7.
Example 2:



Input: events = [[1,2,4],[3,4,3],[2,3,10]], k = 2
Output: 10
Explanation: Choose event 2 for a total value of 10.
Notice that you cannot attend any other event as they overlap, and that you do not have to attend k events.
Example 3:



Input: events = [[1,1,1],[2,2,2],[3,3,3],[4,4,4]], k = 3
Output: 9
Explanation: Although the events do not overlap, you can only attend 3 events. Pick the highest valued three.
 

Constraints:

1 <= k <= events.length
1 <= k * events.length <= 106
1 <= startDayi <= endDayi <= 109
1 <= valuei <= 106
 
Seen this question in a real interview before?
1/6
Yes
No
Accepted
168,930/266.6K
Acceptance Rate
63.4%
*/