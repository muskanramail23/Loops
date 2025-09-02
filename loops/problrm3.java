package loops;

import java.util.Scanner;

//reverse of digits
public class problrm3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number = ");
        int num = sc.nextInt();
        int reversedNumber =0;
        int ans = 0;
        while(num > 0){
            ans = ans * 10 + num % 10;
            num /= 10;
        }
        System.out.println("Reversed number = "+ ans);
    }
}
