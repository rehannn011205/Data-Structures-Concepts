import java.util.Arrays;

class Sol {
    static int dp[][][];
    public static int lcsOf3(String s1, String s2, String s3) {
        // code here
        dp = new int[s1.length()+1][s2.length()+1][s3.length()+1];
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[i].length;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return dp(0,0,0,s1,s2,s3);
    }
    public static int dp(int i,int j,int k,String s1,String s2,String s3){
        if(i>=s1.length() || j>=s2.length() || k>=s3.length()){
            return 0;
        }

        if(dp[i][j][k]!=-1) return dp[i][j][k];

        if(s1.charAt(i)==s2.charAt(j) && s2.charAt(j)==s3.charAt(k)){
            return dp[i][j][k] = 1 + dp(i+1,j+1,k+1,s1,s2,s3);
        }
        else{
            return dp[i][j][k] = Math.max(dp(i,j+1,k,s1,s2,s3),Math.max(dp(i+1,j,k,s1,s2,s3),Math.max(dp(i,j,k+1,s1,s2,s3),Math.max(dp(i+1,j,k+1,s1,s2,s3),Math.max(dp(i,j+1,k+1,s1,s2,s3),Math.max(dp(i+1,j+1,k+1,s1,s2,s3),dp(i+1,j+1,k,s1,s2,s3)))))));
        }
    }
}
public class lcs_of_three_string {
    static void main() {
        String s1 = "ab6g3e";
        String s2 = "auhub776e";
        String s3 = "gygahbue";

        System.out.println(Sol.lcsOf3(s1,s2,s3));
    }
}
