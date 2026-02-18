import java.util.*;
public class tiles{
    int place(int n,int m){
        if (n == m) {
            return 2;
        }
        if (n < m) {
            return 1;
        }
        return place(n - m, m) + place(n - 1, m);
    }
    public static void main(String args[]){
        tiles ob = new tiles();
        int ways = ob.place(4, 2);
        System.out.println("Total ways to place tile=" + ways);
    }
}