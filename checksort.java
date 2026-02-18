import java.util.*;
public class checksort{
    public boolean check(int arr[],int idx){
        if(idx==arr.length-1)
        return true;
        if(arr[idx]>=arr[idx+1])
        return false;
            return check(arr, idx + 1);
    }
    public static void main(String args[]){
        checksort ob=new checksort();
        int[] arr = { 1, 2, 3, 3, 5 };
        boolean res=ob.check(arr,0);
        System.out.println(res);
    }
}