package loops;

import java.util.Scanner;
//count the number of digits
public class problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number :");
        int n = sc.nextInt();
        int numOfDigits = 0;
        int originalNumber = n;
        while(n > 0){
            n = n/10;
            numOfDigits++;
        }
        System.out.println("Number of digits " + originalNumber + " = " + numOfDigits);
    }
}
