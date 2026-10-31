public class Mirror_Path_Sum {
    static class Solution {
        public static int uniquePaths(int[][] grid) {
            int dp[][][] = new int[grid.length][grid[0].length][2];
            for(int i=0;i<grid[0].length;i++){
                if(grid[0][i]==1){
                    dp[0][i][0] = 1;
                    break;
                }
                else{
                    dp[0][i][0] = 1;
                }
            }
            for(int i=0;i<grid.length;i++){
                if(grid[i][0]==1){
                    dp[i][0][1] = 1;
                    break;
                }
                else{
                    dp[i][0][1] = 1;
                }
            }
            for(int i=1;i<dp.length;i++){
                for(int j=1;j<dp[0].length;j++){

                    int up = (dp[i-1][j][0] + dp[i-1][j][1])%1000000007;
                    int left = (dp[i][j-1][0] + dp[i][j-1][1])%1000000007;

                    if(grid[i-1][j]==1){
                        up = dp[i-1][j][0];
                    }
                    if(grid[i][j-1]==1){
                        left = dp[i][j-1][1];
                    }

                    dp[i][j][0] = left;
                    dp[i][j][1] = up;
                }
            }
            return (dp[dp.length-1][dp[0].length-1][0] + dp[dp.length-1][dp[0].length-1][1])%1000000007;
        }
    }

    static void main() {
        int grid[][] = {
                       {0,1,1},
                       {1,1,0}
                       };
        System.out.println(Mirror_Path_Sum.Solution.uniquePaths(grid));
    }
}
