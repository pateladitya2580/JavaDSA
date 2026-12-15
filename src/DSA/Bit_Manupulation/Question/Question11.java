package DSA.Bit_Manupulation.Question;
//LeetCode 1310. XOR Queries of a Subarray
public class Question11 {
    class Solution { // TC: O(n+m), AS: O(1)
        public int[] xorQueries(int[] arr, int[][] queries) {
            int n = arr.length, m = queries.length;
            for(int i=1;i<n;i++){ // arr is now prefix
                arr[i] ^= arr[i-1];
            }
            int[] ans = new int[m];
            for(int i=0;i<m;i++){
                int left = queries[i][0], right = queries[i][1];
                if(left==0) ans[i] = arr[right];
                else ans[i] = arr[left-1] ^ arr[right];
            }
            return ans;
        }
    }

    static void main(String[] args) {

    }
}
