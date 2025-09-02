package loops_pattern;

import java.util.Scanner;

public class pattern4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows :");
        int r = sc.nextInt();
        int i,j;
        for(i = r ;i >=1 ;i--){
            for(j = i ; j >= 1 ;j--){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}
