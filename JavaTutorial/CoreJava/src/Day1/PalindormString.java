package Day1;

import java.util.Scanner;

public class PalindormString {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a String: ");

        String str = scanner.nextLine();

        String OriginalString = str.toLowerCase();

       String rev = "";

//        int lenght = str.length();
//
//        for (int i = lenght-1; i>=0; i--){
//
//            rev = rev + str.charAt(i);
//        }

        char a[] = str.toCharArray();
        int length = str.length();

        for (int i = length-1; i>=0; i-- ){
            rev = rev + a[i];
        }



        if (OriginalString.equals(rev.toLowerCase())){
            System.out.println(OriginalString + " is a Palindrome String");
        }
        else {
            System.out.println(OriginalString + " is not a Palindrome String");
        }

    }
}
