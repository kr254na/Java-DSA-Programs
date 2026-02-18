import java.util.Scanner;

public class guest {
    int invite(int n) {
        if (n <= 1)
            return 1;
        return invite(n - 1) + (n - 1) * invite(n - 2);
    }

    public static void main(String args[]) {
        guest ob = new guest();
        int ways = ob.invite(4);
        System.out.println("Total ways to invite guest single or in pairs:" + ways);
    }
}