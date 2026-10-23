import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Shortest_Path{
    static class Solution {
        static int shortestPath(int[][] mat) {
            // code here
            int dist[][] = new int[mat.length][mat[0].length];
            for(int i=0;i<mat.length;i++){
                for(int j=0;j<mat[0].length;j++){
                    if(mat[i][j]==0){
                        dist[i][j] = -1;
                    }
                }
            }
            for(int i=0;i<mat.length;i++){
                for(int j=0;j<mat[0].length;j++){
                    if(dist[i][j]==-1){
                        if(i>0) mat[i-1][j] = 0;
                        if(j>0) mat[i][j-1] = 0;
                        if(i<mat.length-1) mat[i+1][j] = 0;
                        if(j<mat[0].length-1) mat[i][j+1] = 0;
                    }
                }
            }
            int op[][] = {{0,1},{1,0},{-1,0},{0,-1}};

            for(int i=0;i<dist.length;i++){
                Arrays.fill(dist[i],Integer.MAX_VALUE);
            }
            Queue<int[]> q = new LinkedList<>();
            for(int i=0;i<mat.length;i++){
                if(mat[i][0]==1){
                    q.add(new int[]{i,0,1});
                    dist[i][0] = 1;
                }
            }

            while(!q.isEmpty()){
                int size = q.size();

                for(int k=0;k<size;k++){
                    int curr[] = q.poll();

                    if(curr[1]==mat[0].length-1) return curr[2];

                    int row = curr[0];
                    int col = curr[1];

                    for(int i=0;i<4;i++){
                        int currR = row + op[i][0];
                        int currC = col + op[i][1];

                        if(currR>=0 && currC>=0 && currR<mat.length && currC<mat[0].length && mat[currR][currC]==1 && dist[currR][currC]>curr[2]+1){
                            dist[currR][currC] = curr[2]+1;
                            q.add(new int[]{currR,currC,curr[2]+1});
                        }
                    }
                }
            }
            return -1;
        }
    }

    static void main() {
        int graph[][] = {
                {1,1,1,1,0,1,1},
                {1,0,1,1,0,1,1},
                {1,1,1,1,1,1,1},
                {1,1,1,1,1,1,1}
        };
        System.out.println(Solution.shortestPath(graph));
    }
}
