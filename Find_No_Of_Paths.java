package Data_Structures_Concepts;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    static public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        // code here
        int dp[] = new int[adj.size()];
        Arrays.fill(dp,-1);

        return dfs(u,v,adj,dp);
    }
    static public int dfs(int curr,int end,ArrayList<ArrayList<Integer>> graph,int dp[]){
        if(curr==end) return 1;

        int count = 0;
        for(int nei : graph.get(curr)){
            if(dp[nei]!=-1){
                count+= dp[nei];
                count%= 1000000007;
            }
            else{
                count+= dfs(nei,end,graph,dp);
                count%= 1000000007;
            }
        }

        return dp[curr] = count%1000000007;
    }
}

public class Find_No_Of_Paths {
    static void main() {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        graph.add(new ArrayList<>(List.of(1,3)));
        graph.add(new ArrayList<>(List.of(2,3)));
        graph.add(new ArrayList<>(List.of(3)));
        graph.add(new ArrayList<>());

        System.out.println(Solution.countPaths(graph,0,3));
    }
}
