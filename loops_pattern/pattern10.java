package loops_pattern;

import java.util.Scanner;

public class pattern10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        int r = sc.nextInt();
        int i,j;
        for( i= 0 ;i<= r ;i++)//traversing over row
        {
            // print r-1 spaces
            for (j = 1; j <= r - i; j++) {
                System.out.print(" ");
            }
            for( int k = 1;k<=i;k++)//print 1 to i
            {
                System.out.print(k);
            }
            for( int l = i-1;l >= 1;l--)  // print i-1 to 1
            {
                System.out.print(l);
            }
            System.out.println();
        }
    }
}
