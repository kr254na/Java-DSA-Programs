//Time complexity:O(n!)\
import java.util.*;
public class permutation{
    void display(String s, String perm) {
        if(s.length()==0){
            System.out.println("Permutation:" + perm);
            return;
        }
        for (int i = 0; i < s.length(); i++) {
            display(s.substring(0, i) + s.substring(i+1), perm + s.charAt(i));
        }
    }
    public static void main(String args[]){
        permutation ob=new permutation();
        ob.display("abc","");
    }
}