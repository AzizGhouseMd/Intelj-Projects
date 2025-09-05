package Day1;

import java.util.Scanner;

public class PalindromeNumber {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a Number: ");
        int num = scanner.nextInt();

        int original_number = num;

        int rev = 0;

        while (num != 0){
            rev = rev * 10 + num % 10;
            num = num/10 ;
        }

        if (original_number == rev)
            System.out.println(original_number + " is a Palindrome number");
        else
            System.out.println(original_number + " is not a Palindrome number");


    }
}
