import java.util.*;
public class firstLastOccurence {
    public static int first = -1, last = -1;

    public void occurence(String s, int idx, char ch) {
        if (idx == s.length()) {
            System.out.println("First:" +first);
            System.out.println("Last:" +last);
            return;
        }
        if (first == -1 && s.charAt(idx) == ch) {
            first = idx;
            last = idx;
        } else if (s.charAt(idx) == ch) {
            last = idx;
        }
        occurence(s, idx + 1, ch);
    }

    public static void main(String args[]) {
        firstLastOccurence ob = new firstLastOccurence();
        ob.occurence("Krirkr", 0, 'r');
    }
}