package DSA.Graph.Questions.Algorithm.Dijkstra_s_Algo;

import java.util.PriorityQueue;

//LeetCode 1631. Path With Minimum Effort
public class Question3 {

    class Solution {

        // Triplet class: Row, Column aur us cell tak ka minimum effort store karegi
        class triplet implements Comparable<triplet> {

            int row;
            int col;
            int efforts;

            triplet(int row, int col, int efforts) {
                this.row = row;
                this.col = col;
                this.efforts = efforts;
            }

            // Priority Queue mein minimum effort wala triplet pehle aayega
            public int compareTo(triplet t) {

                // Agar efforts same hain, toh row ke basis par sorting hogi
                if (this.efforts == t.efforts) return this.row - t.row;

                // Minimum effort wala triplet pehle process hoga
                return this.efforts - t.efforts;
            }
        }

        public int minimumEffortPath(int[][] arr) {

            int m = arr.length, n = arr[0].length;

            // Har cell tak pahunchne ka minimum effort store karega
            int[][] ans = new int[m][n];

            // Initially sabhi cells ka effort infinity rakho
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    ans[i][j] = Integer.MAX_VALUE;
                }
            }

            // Starting cell tak pahunchne ka effort 0 hai
            ans[0][0] = 0;

            // Minimum effort wala cell pehle nikalne ke liye Priority Queue
            PriorityQueue<triplet> pq = new PriorityQueue<>();

            // Starting cell ko 0 effort ke saath add karo
            pq.add(new triplet(0, 0, 0));

            // Jab tak Priority Queue empty nahi hoti
            while (pq.size() > 0) {

                // Minimum effort wala triplet nikalo
                triplet top = pq.remove();

                int row = top.row, col = top.col, effort = top.efforts;

                // Agar destination cell mil gaya toh minimum effort return karo
                if (row == m - 1 && col == n - 1) return effort;

                // Going Up (row - 1)
                if (row > 0) {

                    // Current aur upper cell ke height difference ka absolute value
                    int e = Math.abs(arr[row][col] - arr[row - 1][col]);

                    // Previous path ke effort aur current edge difference mein maximum lo
                    e = Math.max(e, effort);

                    // Agar naya effort pehle se stored effort se kam hai
                    if (e < ans[row - 1][col]) {

                        // Upper cell ka minimum effort update karo
                        ans[row - 1][col] = e;

                        // Updated effort ke saath upper cell ko Priority Queue mein add karo
                        pq.add(new triplet(row - 1, col, e));
                    }
                }

                // Going Down (row + 1)
                if (row < m - 1) {

                    // Current aur lower cell ke height difference ka absolute value
                    int e = Math.abs(arr[row][col] - arr[row + 1][col]);

                    // Previous path ke effort aur current edge difference mein maximum lo
                    e = Math.max(e, effort);

                    // Agar naya effort pehle se stored effort se kam hai
                    if (e < ans[row + 1][col]) {

                        // Lower cell ka minimum effort update karo
                        ans[row + 1][col] = e;

                        // Updated effort ke saath lower cell ko Priority Queue mein add karo
                        pq.add(new triplet(row + 1, col, e));
                    }
                }

                // Going Left (col - 1)
                if (col > 0) {

                    // Current aur left cell ke height difference ka absolute value
                    int e = Math.abs(arr[row][col] - arr[row][col - 1]);

                    // Previous path ke effort aur current edge difference mein maximum lo
                    e = Math.max(e, effort);

                    // Agar naya effort pehle se stored effort se kam hai
                    if (e < ans[row][col - 1]) {

                        // Left cell ka minimum effort update karo
                        ans[row][col - 1] = e;

                        // Updated effort ke saath left cell ko Priority Queue mein add karo
                        pq.add(new triplet(row, col - 1, e));
                    }
                }

                // Going Right (col + 1)
                if (col < n - 1) {

                    // Current aur right cell ke height difference ka absolute value
                    int e = Math.abs(arr[row][col] - arr[row][col + 1]);

                    // Previous path ke effort aur current edge difference mein maximum lo
                    e = Math.max(e, effort);

                    // Agar naya effort pehle se stored effort se kam hai
                    if (e < ans[row][col + 1]) {

                        // Right cell ka minimum effort update karo
                        ans[row][col + 1] = e;

                        // Updated effort ke saath right cell ko Priority Queue mein add karo
                        pq.add(new triplet(row, col + 1, e));
                    }
                }
            }

            // Destination tak pahunchne ka minimum effort return karo
            return ans[m - 1][n - 1];
        }
    }

    static void main(String[] args) {

    }
}
/*
 * MINIMUM EFFORT PATH – EFFORT CALCULATION LOGIC
 *
 * Important:
 * Is question mein effort ka matlab total height difference nahi hai.
 * Effort ka matlab hai kisi particular path mein aane wala
 * maximum height difference.
 *
 * Example Path:
 * 1 -> 5 -> 3 -> 8 -> 6
 *
 * Har adjacent cell ke beech height difference:
 * 1 -> 5 = 4
 * 5 -> 3 = 2
 * 3 -> 8 = 5
 * 8 -> 6 = 2
 *
 * Ab in sabhi differences mein maximum value nikalo:
 * max(4, 2, 5, 2) = 5
 *
 * Isliye is poore path ka EFFORT = 5 hoga.
 *
 * Yaad Rakho:
 * - Differences ko ADD nahi karna hai.
 * - Sirf maximum height difference maintain karna hai.
 *
 * Formula:
 * Path Effort = Maximum of all adjacent height differences.
 *
 * Code mein:
 * e = Math.abs(currentHeight - neighbourHeight);
 * e = Math.max(e, effort);
 *
 * Math.abs() -> Current movement ka height difference.
 * Math.max() -> Poore path ka maximum height difference maintain karta hai.
 */