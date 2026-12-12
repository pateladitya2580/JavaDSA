package DSA.Bit_Manupulation.Question;
//Swap 2 numbers(XOR)
public class Question1 {
    static void main(String[] args) {
        int a = 5, b = 9;
        System.out.println(a+" "+b);
        a = a^b;
        b = a^b;
        a = a^b;
        System.out.println(a+" "+b);
    }
}
