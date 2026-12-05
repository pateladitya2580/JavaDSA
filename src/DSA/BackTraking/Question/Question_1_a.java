package DSA.BackTraking.Question;
//Rat in a maze - 1 (2 directions)
public class Question_1_a {
    public static int maze(int sr ,int sc ,int er,int ec ){
        if(sr > er || sc > ec) return 0;
        if(sr == er && sc == ec) return 1;
        int rightways = maze(sr,sc+1,er,ec);
        int downways = maze(sr+1,sc,er,ec);
        int totalways = rightways + downways;
        return totalways;
    }
    public static void print (int sr ,int sc ,int er,int ec,String s){
        if(sr > er || sc > ec) return;
        if(sr == er && sc == ec){
            System.out.println(s);
            return;
        }
        // go right
        print(sr,sc+1,er,ec,s+"R");
        // go down
        print(sr+1,sc,er,ec,s+"D");
    }
    static void main(String[] args) {
        int rows = 2;
        int cols = 2;
        int count = maze(1,1,rows,cols);
        System.out.println(count);
        System.out.println("Print method ke ans");
        print(1,1,rows,cols,"");
    }
}
