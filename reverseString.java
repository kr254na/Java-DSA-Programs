import java.util.*;
public class reverseString {
    public void reverse(String s, int i) {
        if (i == 0) {
            System.out.print(s.charAt(i));
            return;
        }
        System.out.print(s.charAt(i));
        reverse(s, i - 1);
    }

    public static void main(String args[]) {
        reverseString ob = new reverseString();
        ob.reverse("krishna", 7 - 1);
    }
}