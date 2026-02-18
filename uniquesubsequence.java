/**
 *             ""                     0
 *       a            ""              1  2^n-2 calls
 *   ab     a       b    ""           2  2^n-1 calls
 * abc ab  ac a   bc  b c   ""        3  2^n calls
 * Time complexity:O(2^n)
 */
import java.util.*;

class uniquesubsequence {
    public void traverse(String str, int idx, String newstr,HashSet<String> set) {
        if (idx == str.length()) {
            if(set.contains(newstr)){
                return;
            }
            else{
            System.out.println(newstr);
            set.add(newstr);
            return;
            }
        }
        traverse(str, idx + 1, newstr + str.charAt(idx),set);
        traverse(str, idx + 1, newstr,set);
    }

    public static void main(String args[]) {
        HashSet<String> set = new HashSet<>();
        uniquesubsequence ob = new uniquesubsequence();
        ob.traverse("aaa", 0, "", set);
    }
}