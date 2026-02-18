import java.util.*;
public class TowerOfHanoi {
    public void transfer(int n, String source, String helper, String destination) {
        if (n == 1) {
            System.out.println("Disc transferred from " + source + " to " + destination);
            return;
        }
        transfer(n - 1, source, destination, helper);
        System.out.println("Disc trasferred from " + source + " to " + destination);
        transfer(n - 1, helper, source, destination);
    }
    public static void main(String args[]){
        TowerOfHanoi ob = new TowerOfHanoi();
        ob.transfer(3, "S", "H", "D");
    }
}