package DSA.Dynamic_Programming.Dynamic_Programming_2D.Partision_DP;
//Matrix Chain Multiplication
public class Question1 {
    public static int mcm(int i,int j,int[][]arr){
        if(i == j) return 0;
        int minCost = Integer.MAX_VALUE;
        for(int k=i;k<j;k++){
            int x = arr[i][0] * arr[k][1] * arr[j][1];
            int totalCost = mcm(i,k,arr) + mcm(k+1,j,arr) + x;
            minCost = Math.min(minCost,totalCost);
        }
        return minCost;
    }
    // single array input funtion
    public static int Mcm(int i,int j,int[]arr,int[][]dp){
        if(i == j) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        int minCost = Integer.MAX_VALUE;
        for(int k=i;k<j;k++){
            int x = arr[i] * arr[k+1] * arr[j+1];// j plus 1 isliye hua hai kyo ki ek kam liya hai
            int totalCost = Mcm(i,k,arr,dp) + Mcm(k+1,j,arr,dp) + x;// m-2 but humko rightmost chaiye
            minCost = Math.min(minCost,totalCost);
        }
        return dp[i][j] = minCost;
    }
    static void main(String[] args) {
       int[][] arr = {{1,2},{2,3},{3,4}};
        int[]brr = {1,2,3,4};//3 matrices
        int n = arr.length; // 2d array length
        int m = brr.length;// 1d array length
        int[][] dp = new int[m-1][m-1];
        for (int i = 0; i < m-1; i++) {
            for (int j = 0; j < m-1; j++) {
                dp[i][j] = -1;
            }
        }
        System.out.println(mcm(0,n-1,arr));
        System.out.println(Mcm(0,m-2,brr,dp));
    }

}

/* =====================================================================
   MATRIX CHAIN MULTIPLICATION (MCM) - COMPLETE NOTES (2D & 1D FORMAT)
   =====================================================================

   Total Matrices = 4
   Chain Split at index 'k':
     Left subproblem  : i .. k     -->  (1x2) * (2x3)  => resultant (1x3)
     Right subproblem : k+1 .. j   -->  (3x4) * (4x2)  => resultant (3x2)
     Combine cost     : 1 * 3 * 2  (rows_left * common_dim * cols_right)

   ---------------------------------------------------------------------
   1. 2D ARRAY FORMAT (arr[2][4])
   ---------------------------------------------------------------------
   - Row 0 stores NUMBER OF ROWS of each matrix.
   - Row 1 stores NUMBER OF COLUMNS of each matrix.
   - Variables (i, k, k+1, j) point to COLUMNS (each column = 1 matrix).

        col:   i     k    k+1    j
               0     1     2     3
             +-----+-----+-----+-----+
     Row 0   |  1  |  2  |  3  |  4  |   <-- rows of each matrix
             +-----+-----+-----+-----+
     Row 1   |  2  |  3  |  4  |  2  |   <-- cols of each matrix
             +-----+-----+-----+-----+

   How to read Matrix dimensions in 2D array:
     Matrix at col 'c' = arr[0][c] x arr[1][c]
     - Matrix at 'i'   (col 0) = arr[0][i]   x arr[1][i]   = 1 x 2
     - Matrix at 'k'   (col 1) = arr[0][k]   x arr[1][k]   = 2 x 3
     - Matrix at 'k+1' (col 2) = arr[0][k+1] x arr[1][k+1] = 3 x 4
     - Matrix at 'j'   (col 3) = arr[0][j]   x arr[1][j]   = 4 x 2

   ---------------------------------------------------------------------
   2. 1D ARRAY FORMAT (arr[5]) - Standard MCM Input
   ---------------------------------------------------------------------

           +-----+-----+-----+-----+-----+
     arr[] |  1  |  2  |  3  |  4  |  2  |
           +-----+-----+-----+-----+-----+
             ^     ^     ^     ^
             i     k    k+1    j

   How to read Matrix dimensions in 1D array:
     - 1st Matrix (at 'i' = 0)   : arr[0] x arr[1] = 1 x 2
     - 2nd Matrix (at 'k' = 1)   : arr[1] x arr[2] = 2 x 3
     - 3rd Matrix (at 'k+1' = 2) : arr[2] x arr[3] = 3 x 4
     - 4th Matrix (at 'j' = 3)   : arr[3] x arr[4] = 4 x 2

   ---------------------------------------------------------------------
   3. VARIABLE MEANINGS (Quick Cheat Sheet)
   ---------------------------------------------------------------------
   - i     : Start boundary of the current matrix chain segment.
   - j     : End boundary of the current matrix chain segment.
   - k     : Partition / split point inside [i .. j-1] (1D) or [i .. j-1] (2D cols).
             Left part runs up to 'k', Right part starts from 'k+1'.
   - k + 1 : Start of the right sub-chain right after the split at 'k'.
   =====================================================================
    */
/*
## MCM Recursion Flow (Partition DP)

1. **Original Function Call:** Sabse pehle `Mcm(0, 3)` execute hota hai, jisme `i = 0` aur `j = 3` hota hai.

2. **Loop Execution:** `for` loop ke through `k` ki different values decide hoti hain. Har `k` ek possible partition
point represent karta hai.

3. **Recursive Calls:** Har partition ke liye do recursive calls hoti hain:
   - `Mcm(i, k)` → Left partition
   - `Mcm(k+1, j)` → Right partition

4. **i aur j ki New Values:** Recursive calls mein `k` ki value naye `j` ke roop mein aur `k+1` ki value naye `i` ke
roop mein pass hoti hai. Is tarah problem ki range chhoti hoti jaati hai.

5. **Base Case:** Ye process tab tak repeat hota hai jab tak `i == j` nahi ho jaata. Jab base case hit hota hai,
`return 0` execute hota hai, kyunki single matrix ko multiply karne ki zarurat nahi hoti.

6. **Return (Backtracking):** Base case se return hone ke baad control previous recursive function call par wapas aata
hai. Sirf current function call terminate hoti hai, poori recursion nahi.

7. **Cost Calculation:** Recursive calls se returned values ko use karke `totalCost` calculate hota hai:
   `totalCost = Left Cost + Right Cost + Current Multiplication Cost`

8. **Minimum Cost:** Har possible partition ka cost calculate hota hai aur `Math.min()` ki help se minimum cost select
 karke `dp[i][j]` mein store kar diya jaata hai.

**Important:** `k` loop ke through change hota hai, jabki `i` aur `j` recursive calls ke arguments ke through naye
values receive karte hain. Har partition problem ko smaller subproblems mein divide karta hai.
 */