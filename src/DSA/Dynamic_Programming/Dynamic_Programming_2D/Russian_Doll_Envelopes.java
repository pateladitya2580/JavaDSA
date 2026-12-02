package DSA.Dynamic_Programming.Dynamic_Programming_2D;

import java.util.Arrays;

public class Russian_Doll_Envelopes {
    class  Solution {
        public class Envelope  implements Comparable<Envelope>{
            int w ;
            int h ;
            Envelope(int w, int h) {
                this.w = w;
                this.h = h;
            }
            public int compareTo(Envelope e){
                if(this.w == e.w){
                    return e.h - this.h;//desending order
                }
                return this.w - e.w;// assending order
            }
        }
        public int maxEnvelopes(int[][] envelopes) {
            int n =  envelopes.length;
            Envelope [] arr = new Envelope [n];
            for (int i = 0; i < n; i++) {
                int w  = envelopes[i][0];
                int h = envelopes[i][1];
                arr[i] = new Envelope(w, h);
            }
            Arrays.sort(arr);
            //LIS on this arr.h
            int[] dp1 = new int[n];
            int max = 0;
            for (int i = 0; i <n ; i++) {
                for (int j = 0; j <= i-1; j++) {
                    if(arr[j].h<arr[i].h){
                        dp1[i] = Math.max(dp1[i],dp1[j]);
                    }
                }
                dp1[i] += 1;
                max = Math.max(max,dp1[i]);
            }
            return max;
        }
    }

    static void main(String[] args) {

    }
}
