package Day1;

import java.util.Scanner;

public class CountSumOfDigits {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");

        int num = sc.nextInt();
        int sum = 0;

        while (num > 0) //1234 123 12 1
        {
            sum = sum + num%10; //4+3+2+1
            num = num/10; //123 12 1 0

        }

        System.out.println("Sum of Digits are : " + sum);

    }
}
