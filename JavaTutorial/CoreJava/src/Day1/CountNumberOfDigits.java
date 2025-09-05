package Day1;

import java.util.Scanner;

public class CountNumberOfDigits {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number: ");

        int num = scanner.nextInt();

        int count = 0;

        while (num>0){
            num = num / 10; //24;
            count++;
        }

        System.out.println("Number of Digits : " + count);
    }
}
