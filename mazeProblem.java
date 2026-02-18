import java.util.*;
public class mazeProblem{
    int countpaths(int i, int j, int r, int c) {
        if (i == r || j == c)
            return 0;
        if(i==r-1 && j==c-1)
            return 1;
        return countpaths(i + 1, j, r, c) + countpaths(i, j + 1, r, c);
    }
    public static void main(String args[]){
        mazeProblem ob=new mazeProblem();
        int paths = ob.countpaths(0, 0, 4, 4);
        System.out.println("Total paths:"+paths);
    }
}