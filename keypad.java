//Time complexity:4^n
import java.util.*;
public class keypad {
    public String[] pad = { ".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz" };

    void printCombo(String str, int idx, String combination) {
        if (idx == str.length()) {
            System.out.println(combination);
            return;
        }
        String mapping = pad[str.charAt(idx) - '0'];
        for (int i = 0; i < mapping.length(); i++) {
            printCombo(str, idx+1, combination+mapping.charAt(i));
        }
    }

    public static void main(String args[]) {
        keypad ob = new keypad();
        ob.printCombo("23", 0, "");
    }
}