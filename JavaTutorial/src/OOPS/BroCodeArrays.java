package OOPS;

import java.util.Arrays;
import java.util.Scanner;

public class BroCodeArrays {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] Mcdonals;
        int size;

        System.out.print("What # of combo you want: ");
        size = scanner.nextInt();
        scanner.nextLine();

        Mcdonals = new String[size];

        for (int i =0; i < Mcdonals.length; i++){

            System.out.print("Enter the Combo: ");
            Mcdonals[i] = scanner.nextLine();



        }

        System.out.print("You have Ordered : ");

        for (String Mcdonal : Mcdonals){


            System.out.print(Mcdonal + " ");
        }



        scanner.close();



    }
}
