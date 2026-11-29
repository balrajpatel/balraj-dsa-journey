import java.util.*;
public class PaintGridThreeColors1931{
    static int[][] dp;
    static final int MOD = 1_000_000_007;
    public static int colorTheGrid(int m, int n) {
        List<String> states = new ArrayList<>();
        generateStates("",'1',states,0,m);

        dp = new int[states.size()+1][n + 1];

        for(int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }

                    // dummy state = states.size() 
        return solve(states.size(), states, 0, n);

    }
// ***** state represents a single row only is filled with colors  with all validations;


    static int solve(int prevStateIndex, List<String> states,  int curCol, int n){
        if(curCol == n){
            return 1; // found one possible ways;
        }

        if(dp[prevStateIndex][curCol]!= -1)return dp[prevStateIndex][curCol];
        int ways =0;

        for(int i =0; i<states.size(); i++){
            if(curCol == 0){
                ways = (ways + solve(i, states, curCol + 1, n)) % MOD;

            } else{
                if(i==prevStateIndex)continue;
                String prevState = states.get(prevStateIndex);
                String curState = states.get(i);
                boolean isValidState = true;
                for(int j =0; j<curState.length(); j++){
                    if(curState.charAt(j) == prevState.charAt(j)){
                        isValidState = false;
                        break;
                    }
                }
                if(isValidState){  // since currentstate becomes previous states, ===> i becomes prevStateIndex;
                    ways = (ways + solve(i, states, curCol + 1, n)) % MOD;
                }
            }
        }
        return dp[prevStateIndex][curCol] = ways;
    }

    static void generateStates(String state, char prevChar, List<String> states, int i, int m){
        if(i==m){
            states.add(state);
            return ;
        }
        for(char ch: "RGB".toCharArray()){
            if(prevChar!=ch){
                generateStates(state + ch, ch, states, i + 1, m);
            }
        }
    }
    public static void main(String[] args){
        System.out.println(colorTheGrid(1,2));  // 6
        System.out.println(colorTheGrid(5,5));  // 580986
    }
}