package DSA.Bit_Manupulation.Question;
//XOR of numbers in a given range
public class Question10 {
    public static int xor(int n){
        if(n%4 == 1) return 1;
        else if(n%4 == 2) return n+1;
        else if(n%4 == 3) return 0;
        else return n;// else if(n%4 == 0) return n;
    }
    static void main(String[] args) {
        int a = 3;
        int b = 9;
        int ans = xor(2) ^xor(9);
        System.out.println(ans);
    }
}
