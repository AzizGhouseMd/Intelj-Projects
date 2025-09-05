package OOPS;

import java.sql.SQLOutput;
import java.util.Scanner;

public class BankingProgram {

   static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {


        double balance = 0;
        boolean isRunning = true;
        int choice;

        while (isRunning){

            System.out.println("------------------");
            System.out.println("  BANKING SYSTEM  ");
            System.out.println("------------------");
            System.out.println("1. SHOW BALANCE ");
            System.out.println("2. DEPOSIT");
            System.out.println("3. WITHDRAW");
            System.out.println("4. EXIT");
            System.out.println("------------------");

            System.out.print("Enter Your Choice : ");
            choice = scanner.nextInt();



            switch (choice){

                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE");
            }

        }
        System.out.println("------------------------");
        System.out.println("Thankyou have a good day");
        scanner.close();
    }

    //Showing balance

    static void showBalance(double balance){
        System.out.println("------------------");
        System.out.printf("$%.2f\n", balance);

    }

    // depositing amount into the account
    static double deposit(){
        double amount;

        System.out.print("Enter an amount to be deposited: ");
        amount = scanner.nextDouble();


        if (amount < 0 ){
            System.out.println("Amount can't be negative");
            return 0;
        }
        else {
            return amount;
        }


    }

    //Withdraw the amount from the account.
    static double withdraw(double balance){

        double amount;

        System.out.print("Enter amount to be withdraw: ");
        amount = scanner.nextDouble();

        if (amount > balance){
            System.out.println("Insufficent Fund in Account");
            return 0;
        }
        else if (amount < 0){
            System.out.println("Amount cannot be negative");
            return 0;
        }
        else {
            return amount;
        }
    }
}
