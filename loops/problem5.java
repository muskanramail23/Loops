package loops;

import java.util.Scanner;
// factorial of first n numbers
public class problem5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number = ");
        int num = sc.nextInt();
        int i ;
        int fact = 1;
        for(i = 1; i<= num ;i++){
            fact = fact * i;
        }
        System.out.println("Factorial  = "+ fact);
    }
}
