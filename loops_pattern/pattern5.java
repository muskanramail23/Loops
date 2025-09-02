package loops_pattern;

import java.util.Scanner;

//pyramid
public class pattern5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        int r = sc.nextInt();
        int i,j;
        for( i= 0 ;i<= r ;i++)//traversing over row
        {
            // print r-1 spaces
            for(j=1;j<=r-i;j++){
                System.out.print(" ");
            }
            // print 2*i-1 *
            for(int k = 1;k<=2*i-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
