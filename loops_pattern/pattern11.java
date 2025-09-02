package loops_pattern;

import java.util.Scanner;

public class pattern11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows :");
        int r = sc.nextInt();
       // int c = sc.nextInt();
        int i , j;
        for( i=1 ; i<= r ; i++) {
            for (j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (i = r; i >= 1; i--) {
            for ( j = i-1; j >= 1; j--) {
                System.out.print("*");
                }
                System.out.println();
        }
    }
}

