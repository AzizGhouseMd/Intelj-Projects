package Day2;

import java.util.Scanner;

public class PrimeNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int count = 0;

        if (num > 1) {
            for (int i = 1; i <= num; i++) {
                if (num % i == 0)
                    count++;

            }

            if (count == 0) {
                System.out.println(num + " is a Prime Number.");
            } else {
                System.out.println(num + " is not a prime number.");
            }


        } else if (num == 0 ) {

            System.out.println("Please Enter a Natural Numbers.");
        }
        else if (num < 0){
            System.out.println( num + " is a Negative Number.");
        }


    }
}
