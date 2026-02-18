import java.util.*;
class pattern {
    public static void main(String args[])
    {
        int n=5;
        int sp;
        for(int i=1;i<=n;i++)
        {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            sp = 2 * (n - i);
            for (int j = 1; j <= sp; j++)
                System.out.print(" ");
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n;i>=1;i--)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            sp = 2 * (n - i);
            for (int j = 1; j <=sp; j++)
                System.out.print(" ");
                for(int j=1;j<=i;j++)
                {
                    System.out.print("*");
                }
                System.out.println();
        }
        for(int i=1;i<=n;i++)
        {
            System.out.println();
            for (int j = 1; j <= n-i; j++) {
                System.out.print("  ");
            }
            for (int j = i; j>=1; j--) {
                System.out.print(j+" ");
            }
            for (int j = 2; j <= i; j++) {
                System.out.print(j+" ");
            }
        }
    }
}