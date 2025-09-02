package loops;

import java.util.Scanner;
//sum of digits
public class problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number = ");
        int num = sc.nextInt();
        int sum = 0;
        int n = num;
        while(num > 0){
            sum += num % 10;
            num = num /10;
        }
        System.out.println("Sum of digit " + n +" = "+sum);
    }
}
