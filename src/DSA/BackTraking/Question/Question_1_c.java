package DSA.BackTraking.Question;
//Rat in a maxze - 3
/*
Q1: Rat in a maze - 3

A maze is an N*N binary matrix of blocks where the upper left block is known as
the Source block, and the lower rightmost block is known as the Destination block.
If we consider the maze, then maze[0][0] is the source, and maze[N-1][N-1] is the
destination. Our main task is to reach the destination from the source. We have
considered a rat as a character that can move  forward ,backward,upward, downwards.

In the maze matrix, a few dead blocks will be denoted by 0 and active blocks will
be denoted by 1. A rat can move only in the active blocks.

 */
public class Question_1_c {
    public static void print(int sr,int sc, int er,int ec,String s,int[][]maze,boolean[][]isVisited){
        if(sr<0 || sc < 0) return;
        if(sr>er || sc > ec) return;
        if(sr == er && sc == ec){
            System.out.println(s);
            return;
        }
        if(maze[sr][sc]== 0) return;
        if(isVisited[sr][sc]== true) return;
        //check
        isVisited[sr][sc] = true;
        //go right
        print(sr, sc+1, er, ec, s+"R", maze, isVisited);
        //go down
        print(sr+1, sc, er, ec, s+"D", maze, isVisited);
        //go left
        print(sr, sc-1, er, ec, s+"L", maze, isVisited);
        //go up
        print(sr-1, sc, er, ec, s+"U", maze, isVisited);
        //backtracking

        isVisited[sr][sc] = false;
    }
    static void main(String[] args) {
        int row = 3;
        int col = 4;
        int [][] maze = { {1,0,1,1}
                         ,{1,1,1,1}
                         ,{1,1,0,1}};
        boolean[][] isVisited = new boolean[row][col];
        print(0,0,row-1,col-1,"",maze,isVisited);
    }
}
