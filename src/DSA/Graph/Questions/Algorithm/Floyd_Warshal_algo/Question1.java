package DSA.Graph.Questions.Algorithm.Floyd_Warshal_algo;
//LeetCode 1334. Find the City With the Smallest Number of Neighbors at a Threshold Distance
public class Question1 {

    class Solution {
        public int findTheCity(int n, int[][] edges, int threshold) {

            // Step 1: Distance matrix banao
            int[][] dist = new int[n][n];

            // Initially har city se doosri city ka distance infinity rakho
            for(int i = 0; i < n; i++)
                for(int j = 0; j < n; j++)
                    dist[i][j] = Integer.MAX_VALUE;

            // Step 2: Graph ki direct edges ko distance matrix mein store karo
            // Graph undirected hai, isliye u -> v aur v -> u dono taraf distance same hoga
            for(int[] arr : edges) {
                int u = arr[0];
                int v = arr[1];
                int wt = arr[2];

                dist[u][v] = wt;
                dist[v][u] = wt;
            }

            // Step 3: Floyd Warshall Algorithm
            // Har city k ko intermediate city maan kar shortest distance find karo
            for(int k = 0; k < n; k++) { // Through k

                for(int i = 0; i < n; i++) {

                    // i aur k same hain toh skip karo
                    if(i == k) continue;

                    for(int j = 0; j < n; j++) {

                        // k aur j same hain toh skip karo
                        if(j == k) continue;

                        // Check karo ki i se k aur k se j tak jaana possible hai ya nahi
                        if(dist[i][k] != Integer.MAX_VALUE &&
                                dist[k][j] != Integer.MAX_VALUE) {

                            // Direct distance aur k ke through jaane wale distance mein
                            // jo minimum hoga, wahi shortest distance hoga
                            dist[i][j] = Math.min(
                                    dist[i][j],
                                    dist[i][k] + dist[k][j]
                            );
                        }
                    }
                }
            }

            // Step 4: Question ka answer find karo
            int minCity = -1;
            int minCount = Integer.MAX_VALUE;

            // Har city ko source city maan kar check karo
            for(int i = 0; i < n; i++) {

                int count = 0;

                // Count karo ki city i se kitni cities threshold distance ke andar hain
                for(int j = 0; j < n; j++) {

                    // Khud ki city ko count nahi karna hai
                    if(i == j) continue;

                    // Agar shortest distance threshold ke equal ya less hai
                    // toh us city ko reachable count mein include karo
                    if(dist[i][j] <= threshold) count++;
                }

                // Minimum reachable cities wali city select karo
                // Agar count same hai toh larger index wali city return karo
                if(count <= minCount) {
                    minCount = count;
                    minCity = i;
                }
            }

            // Final answer: minimum reachable cities wali city
            // Tie hone par maximum city number return hoga
            return minCity;
        }
    }

    static void main(String[] args) {

    }
}
/*
Aisi city find karo jiske reachable neighbouring cities ki count minimum ho
aur un sabhi cities ka shortest distance given distanceThreshold se kam ya
equal ho.

Agar multiple cities ka minimum count same hai, toh largest city number
return karo.
 */