package DSA.Graph.Questions.Algorithm.Floyd_Warshal_algo;

public class Basic {
    public static void floydWarshall(int[][] dist) {

        int n = dist.length;

        // Har node ko intermediate node (k) maan kar check karo
        for(int k = 0; k < n; k++) {

            for(int i = 0; i < n; i++) {

                for(int j = 0; j < n; j++) {

                    // Agar i se k aur k se j jaana possible hai
                    if(dist[i][k] != Integer.MAX_VALUE &&
                            dist[k][j] != Integer.MAX_VALUE) {

                        // Direct distance vs k ke through distance
                        dist[i][j] = Math.min(
                                dist[i][j],
                                dist[i][k] + dist[k][j]
                        );
                    }
                }
            }
        }
    }

    public static void main(String[] args) {

        int INF = Integer.MAX_VALUE;

        // Graph ki distance matrix
        int[][] dist = {
                {0,   5,   INF, 10},
                {INF, 0,   3,   INF},
                {INF, INF, 0,   1},
                {INF, INF, INF, 0}
        };

        // Floyd Warshall call
        floydWarshall(dist);

        // Final shortest distance matrix print karo
        for(int i = 0; i < dist.length; i++) {

            for(int j = 0; j < dist.length; j++) {

                if(dist[i][j] == INF)
                    System.out.print("INF ");
                else
                    System.out.print(dist[i][j] + " ");
            }

            System.out.println();
        }
    }
}
/*
0 5 8 9
INF 0 3 4
INF INF 0 1
INF INF INF 0
 */

/*
Floyd Warshall Algorithm – Basic Logic

Goal:
Graph ke har node se har doosre node tak shortest distance find karna.

Step-by-step Algorithm:

1. Sabse pehle ek dist[][] matrix banao.

2. Diagonal elements (dist[i][i]) ko 0 rakho,
   kyunki kisi node se khud tak distance 0 hota hai.

3. Jahan direct edge available hai,
   wahan uska weight store karo.

4. Jahan direct edge nahi hai,
   wahan INF (Integer.MAX_VALUE) store karo.

5. Ab har node k ko intermediate node maan kar check karo.

6. Har source i aur destination j ke liye check karo:

   Direct distance = dist[i][j]

   K ke through distance = dist[i][k] + dist[k][j]

7. Dono distances mein jo minimum hai,
   use dist[i][j] mein update kar do.

   dist[i][j] = Math.min(
       dist[i][j],
       dist[i][k] + dist[k][j]
   );

8. Jab saare intermediate nodes check ho jaayein,
   tab dist[][] matrix mein all-pairs shortest distances mil jaayenge.

Loop Explanation:

k = Intermediate node
i = Source node
j = Destination node

Time Complexity: O(V^3)
Space Complexity: O(V^2)
*/