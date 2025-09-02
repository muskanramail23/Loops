package loops_pattern;

import java.util.Scanner;

public class pattern1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows and columns:");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int i,j;
        for(i=1;i <= r;i++){
            for(j = 1 ;j<= c ;j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
