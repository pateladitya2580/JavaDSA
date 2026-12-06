package DSA.BackTraking.Question;

import java.util.ArrayList;
import java.util.List;

// permutation of String
public class Question_2_a {
    public static void printp(String str,String t,List<String> l ){
        if(str.equals("")){
           l.add(t);
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            String left = str.substring(0,i);
            String right = str.substring(i+1);
            String rem = left +right;
            printp(rem,t+ch,l);
        }
    }
    static void main(String[] args) {
        String str = "abc";
        List<String> l = new ArrayList<>();
        printp(str,"",l);

        for(String s : l){
            System.out.println(s);
        }
    }
}
