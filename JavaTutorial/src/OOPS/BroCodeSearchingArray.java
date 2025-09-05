package OOPS;

import java.util.Scanner;

public class BroCodeSearchingArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = {1, 4, 7, 2, 0, 6};
        String[] fruits = {"banana", "apple", "pineapple"};

        System.out.println("Enter the a fruit to search in array: ");
        String target = sc.nextLine();
        boolean isFound = false;


        for (int i = 0; i < fruits.length; i++){
            if (target.equals(fruits[i])){
                System.out.println("Element found at the index : " + i);
                isFound = true;
                break;
            }
        }

        if (!isFound){
            System.out.println("Element is not found in the array");
        }

    }

}
