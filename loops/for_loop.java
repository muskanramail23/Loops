package loops;

import java.util.Scanner;

public class for_loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number :");
        int n = sc.nextInt();
        int sum = 0;
        int num ;
        for(num = 1 ;num<=n;num++)
        {
            sum = sum + num;
        }
        System.out.println("Sum ="+sum);
    }
}
