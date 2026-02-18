
/**
 *             ""                     0
 *       a            ""              1  2^n-2 calls
 *   ab     a       b    ""           2  2^n-1 calls
 * abc ab  ac a   bc  b c   ""        3  2^n calls
 * Time complexity:O(2^n)
 */
import java.util.*;
class subsequence {
    public void traverse(String str, int idx, String newstr) {
        if (idx == str.length()) {
            System.out.println(newstr);
            return;
        }
        traverse(str, idx + 1, newstr + str.charAt(idx));
        traverse(str, idx + 1, newstr);
    }
    public static void main(String args[]) {
        subsequence ob = new subsequence();
        ob.traverse("abc", 0, "");
    }
}