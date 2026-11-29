import java.util.*;
public class CsesPermutation{
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        int[] choices = new int[n];
        for(int i =0;i<n;i++){
            choices[i] = i+1;
        }
        boolean visited[] = new boolean[n];
        List<Integer> ans = new ArrayList<>();
        if(solve(0,-1,ans, visited, choices, n)){
            for(int i =0; i<ans.size(); i++){
                if(i == ans.size()-1){
                    System.out.print(ans.get(i));
                }
                else{
                    System.out.print(ans.get(i) + " ");

                }
            }
        }else {
            System.out.print("NO SOLUTION");
        }
        
    }
    static boolean solve(int current, int prevElement, List<Integer> ans, boolean visited[], int[] choices, int n){
        if(current == n){
            return true;
        }
        for(int i =0;i<choices.length; i++){
            if(visited[i] || prevElement +1 == choices[i] || prevElement -1 == choices[i]) continue;

            visited[i] = true;
            ans.add(choices[i]);
            
            if(solve(current+1, choices[i], ans, visited, choices, n)){
                return true;
            }

            ans.remove(ans.size()-1);

            visited[i] = false;
        }
        return false;
    }
}