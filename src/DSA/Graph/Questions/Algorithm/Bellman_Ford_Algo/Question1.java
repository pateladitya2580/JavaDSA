package DSA.Graph.Questions.Algorithm.Bellman_Ford_Algo;

import java.util.Arrays;

//LeetCode 743. Network Delay Time
public class Question1 {
    class Solution {
        public int networkDelayTime(int[][] times, int n, int src) {
            int[]dist = new int[n+1];
            Arrays.fill(dist,Integer.MAX_VALUE);
            dist[src] = 0;
            for(int x = 1;x<=n;x++){
                //n-1 times edges travel
                for(int i = 0;i<times.length;i++){// all edges relax
                    int u = times[i][0];
                    int v = times[i][1];
                    int wt = times[i][2];
                    if(dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]){
                        dist[v] = dist[u]+wt;
                    }
                }
            }
            //nth time relaxation for -ve detection
            for(int i = 0;i<times.length;i++){// all edges relax
                int u = times[i][0];
                int v = times[i][1];
                int wt = times[i][2];
                if(dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[v]){
                   return -1;//indicating a negative cycle
                }
            }
            int M = 0;
            for(int i = 1 ;i<=n;i++){
                if(dist[i] == Integer.MAX_VALUE) return -1;
                M = Math.max(M,dist[i]);
            }
            return M;
        }
    }
    static void main(String[] args) {

    }
}
