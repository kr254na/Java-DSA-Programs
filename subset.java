//Time complexity:O(2^n)
import java.util.*;
public class subset {
    void printSubset(ArrayList<Integer> set)
    {
        for (int i = 0; i < set.size(); i++) {
            System.out.println(set.get(i) + " ");
        }
        System.out.println();
    }
    public void findsubset(int n, ArrayList<Integer> set) {
        if (n == 0) {
            printSubset(set);
            return;
        }
        set.add(n);
        findsubset(n - 1, set);
        set.remove(set.size()-1);
        findsubset(n - 1, set);
    }

    public static void main(String args[]) {
        subset ob = new subset();
        ArrayList<Integer> set = new ArrayList<>();
        ob.findsubset(3, set);
    }
}