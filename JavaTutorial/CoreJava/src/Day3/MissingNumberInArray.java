package Day3;

public class MissingNumberInArray {

    public static void main(String[] args) {

        int num[] = {1,2,3,4,5,7,8,9};

        int sum1 = 0;

        for (int i = 0; i < num.length; i++){
            sum1 = sum1 + num[i];
        }
        System.out.println("Sum of Elements in an array is: " + sum1);

        int sum2 = 0;

        for (int i = 1; i <=9; i++){
            sum2 = sum2 + i;

        }
        System.out.println("Sum of the range in an array is : " + sum2);

        System.out.println("Missing Number in an array: " + (sum2 - sum1));
    }
}

