package Day3;

import java.util.Scanner;

public class SumOfElementsInArray {

    public static void main(String[] args) {

        int num[] = {5,4,3,2};
        int sum = 0;
//
//        for (int i = 0; i <= num.length-1; i++) {
//            sum = sum + num[i];
//        }

        //Enhanced for Loop

        for (int value : num){
            sum = sum+value;
        }
        System.out.println("Sum of Numbers in an Array: " + sum);
    }
}
