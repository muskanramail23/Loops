package loops_pattern;

import java.util.Scanner;

public class pattern7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows and column:");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int i,j;
        for( i = 1;i<= r;i++){
            for(j=1;j<=c;j++) {
                //for hollow printing
//                if (i == 1 || i == r || j == 1 || j == c) {
//                    System.out.print(j);
//                }
//                else{
//                    System.out.print(" ");
//                }
                System.out.print(j);
            }
            System.out.println();
        }
    }
}


