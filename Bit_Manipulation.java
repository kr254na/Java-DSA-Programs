import java.util.*;
class Bit_Manipulation
{
    int bitmask;
    int getbit(int n,int pos)
    {
        bitmask = 1 << pos;
        if((bitmask & n) ==0)
            return 0;
            else
                return 1;
    }

    int setbit(int n, int pos) {
        bitmask = 1 << pos;
        n = n | bitmask;
        return n;
    }

    int clearbit(int n, int pos) {
        bitmask = 1 << pos;
        bitmask = ~bitmask;
        n = n | bitmask;
        return n;
    }

    int updatebit(int n,int pos,int operation)
    {
        bitmask = 1 << pos;
        if (operation == 1) 
            n = n | bitmask;
        else if(operation==0)
            n = n | (~bitmask);
        return n;
    }
    public static void main(String[] args) {
        Bit_Manipulation ob=new Bit_Manipulation();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = sc.nextInt();
        int result=ob.setbit(num, 01);
        System.out.println(result);       
    }
}