import java.util.Scanner;

public class ForLoopInArray {
    public static void main(String[] args) {
        //initialize the array


        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number in the array: ");
        int num =  scanner.nextInt();

        int[] array = new int[num];


        System.out.println("Enter " + num + " elements: ");
        for (int i = 0; i < num ; i++){
            array[i] = scanner.nextInt();
        }
         //Printing the array elements
         for (int i=0; i<array.length; i++){
             System.out.print(array[i] + " ");
         }

         // Sum of all elements of an array
         int sum = 0;
         for (int i =0; i< array.length; i++){
             sum += array[i];
         }

        System.out.println("Sum of all the arrays is : " + sum);

         //Finding the largest element in the array

        int min = array[0];
        for (int i =1; i < array.length; i++){
            if (array[i]< min){
                min = array[i];
            }
        }
        System.out.println("Smallest number in the array is " + min);
    }
}
