package Day1;

import java.util.Scanner;

public class CountNumberEvenOrOdd {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num = scanner.nextInt();

        int even_count = 0;
        int odd_count = 0;


        while (num > 0)  // 1234 123 12 1
        {
            int rem = num % 10; // 4 3 2

            if (rem % 2 == 0)
            {
                even_count++; // 1+1
            } else
            {
                odd_count++; // 1+1
            }

            num = num / 10; //123 12 1 0
        }

        System.out.println("Even count is : " + even_count);
        System.out.println("Odd Count is : " + odd_count);

    }
}
