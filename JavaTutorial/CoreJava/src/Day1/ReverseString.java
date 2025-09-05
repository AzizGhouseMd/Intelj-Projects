package Day1;

import java.util.Scanner;

public class ReverseString {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String str = sc.next();
        String rev = "";

        /*

        1. Using (String Concatenation) method

        int length = str.length();

        for (int i = length-1; i >= 0; i-- ){

                rev = rev + str.charAt(i);
        }

        System.out.println("Reverse String: " + rev);


         */



       // 2.Using Character Array

        char a[] = str.toCharArray();
        int length = str.length();

        for (int i = length-1; i>=0; i--)
        {
            rev = rev + a[i];
        }

        System.out.println("Reverse String is : " + rev.toLowerCase() + " "  + rev.toUpperCase());



        /*

        3. Using String Buffer Class

        StringBuffer sb = new StringBuffer(str);
        System.out.println("Reverse String : "+ sb.reverse());

         */

    }
}
