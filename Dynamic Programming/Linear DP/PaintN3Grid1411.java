import java.util.*;
public class PaintN3Grid1411{
    static int[][] dp;
    static final int MOD = 1_000_000_007;
    public static int numOfWays(int n) {
       List<String> states = new ArrayList<>();
       generateStates(0,3,states, "");
       dp = new int[n+1][states.size()+1];
        for(int  i =0; i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }
                            // Dummy previous state = states.size()
       return solve(0, n,  states.size(), states);

    }

    // Number of ways to paint the remaining rows, given that the previous row has configuration prevStateIndex.
    static int  solve(int curRowIndex, int n, int prevStateIndex, List<String> states){
        if(curRowIndex == n){
            return dp[curRowIndex][prevStateIndex] = 1;
        }
        if(dp[curRowIndex][prevStateIndex]!= -1)return dp[curRowIndex][prevStateIndex];
        int ways = 0;
        for(int  i =0; i < states.size(); i++){
            if(curRowIndex == 0){
                ways = (ways + solve(curRowIndex+1, n, i, states)) % MOD;
            }else {
                if(i!=prevStateIndex){
                    String prevState = states.get(prevStateIndex);
                    boolean isValidState = true;
                    // curState and prevState (or all states will have same size of 3 (size of 1 row));
                    String curState = states.get(i);
                    for(int j =0; j< curState.length(); j++){
                        if(curState.charAt(j) == prevState.charAt(j)){
                            isValidState = false;
                            break;
                        }
                    }
                    if(isValidState){
                        ways = (ways + solve(curRowIndex+1, n, i, states)) % MOD;
                    }
                }
            }
        }
        return dp[curRowIndex][prevStateIndex] =   (int)ways;
    }

    static void generateStates(int i , int n, List<String> states, String state){
        if(i==n){
            states.add(state);
            return;

        }

        for(char ch: "RYG".toCharArray()){
            if(i>0){
                if(ch!= (state.charAt(i-1))){
                    generateStates(i+1, n, states, state + ch);
                }
            }else{
                generateStates(i+1, n, states, state + ch);
            }
        }
    }
    public static void main(String[] args){
        System.out.println(numOfWays(500)); // 350959293

    }
}