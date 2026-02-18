import java.util.*;

public class movechar {
    static String newstr = "";
    static int count = 0;
    //O(2n)=O(n)
    public void move(String s, char c, int idx) {
        if (idx == s.length()) {
            for (int i = 0; i < count; i++) {
                newstr += c;
            }
            System.out.println(newstr);
            return;
        }
        if (s.charAt(idx) == c) {
            count++;
        } else {
            newstr += s.charAt(idx);
        }
        move(s, c, idx + 1);
    }

    public static void main(String args[]) {
        movechar ob = new movechar();
        ob.move("Krishna Agarwal", 'a', 0);
    }
}