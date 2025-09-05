package Day1;

import java.util.Scanner;

public class LargestNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);  //10 20 30
        System.out.print("Enter a number 1: ");
        int num1 = sc.nextInt();

        System.out.print("Enter a number 2: ");
        int num2 = sc.nextInt();

        System.out.print("Enter a number 3: ");
        int num3 = sc.nextInt();

        if (num1==num2 && num2==num3 && num3==num1){
            System.out.println("All Numbers are equal");
        }
        else if (num1 > num2  && num1 > num3){
            System.out.println(num1 + " is largest number");
        }
        else if (num2 > num1 && num2 > num3){
            System.out.println(num2 +" is largest number");
        }
        else if (num3>num1 && num3> num2){
            System.out.println(num3 + " is largest number");
        }
        else {
            System.out.println("Invalid numbers");
        }


    }
}
