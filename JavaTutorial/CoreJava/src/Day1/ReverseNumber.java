package Day1;

import java.util.Scanner;

public class ReverseNumber {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a Number: ");

        int num = scanner.nextInt();

        /*

        Using Algorithm

        int reverse = 0;

        while (num > 0){

            reverse = reverse * 10 + num % 10;
            num = num / 10;
        }

         */

        /*Using StringBuffer Class

        StringBuffer sb = new StringBuffer(String.valueOf(num));
        StringBuffer reverse =  sb.reverse();

         */

        StringBuilder sb = new StringBuilder();
        sb.append(num);
        StringBuilder reverse = sb.reverse();

                System.out.println("Reverse Number is : " + reverse);


    }
}


