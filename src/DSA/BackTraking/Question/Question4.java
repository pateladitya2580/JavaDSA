package DSA.BackTraking.Question;
//LeetCode 2596 ,Check knight tour configuration
public class Question4 {
    class Solution {
        public boolean checkValidGrid(int[][] grid) {
            if(grid[0][0] != 0) return false;
            return helper(grid,0,0,0);
        }

        private boolean helper(int[][] grid, int row, int col , int nums) {
            int n = grid.length;
            if(grid[row][col]== n*n-1) return true;
            int i , j;
            //2 up 1 right
            i = row-2;
            j = col +1;
            if(i>= 0 && j<n && grid[i][j]== nums+1) return helper(grid,i,j,nums+1);
            //2 up 1 left
            i = row-2;
            j = col-1;
            if(i>= 0 && j>=0 && grid[i][j]== nums+1) return helper(grid,i,j,nums+1);

            //2 down 1 right
            i = row+2;
            j = col +1;
            if(i < n && j<n && grid[i][j]== nums+1) return helper(grid,i,j,nums+1);
            //2 down 1 left
            i = row+2;
            j = col-1;
            if(i < n && j>=0 && grid[i][j]== nums+1) return helper(grid,i,j,nums+1);

            //2 right 1 up
            i = row-1;
            j = col +2;
            if( i>= 0 && j <n && grid[i][j]== nums+1) return helper(grid,i,j,nums+1);

            //2 right 1 down
            i = row+1;
            j = col +2;
            if( i < n  && j <n && grid[i][j]== nums+1) return helper(grid,i,j,nums+1);

            //2 left 1 up
            i = row-1;
            j = col -2;
            if( i >= 0 && j >=0 && grid[i][j]== nums+1) return helper(grid,i,j,nums+1);

            //2 left 1 down
            i = row+1;
            j = col -2;
            if( i < n  && j >= 0 && grid[i][j]== nums+1) return helper(grid,i,j,nums+1);
            return false;
        }
    }
    static void main(String[] args) {

    }
}
