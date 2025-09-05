package Day3;

public class PrintEvenOrOddNumbersInArray {

    public static void main(String[] args) {

        int num[] = {1, 0, 3, 6, 4, 8};

        System.out.println("-----Even numbers in the Array-----");
//        for (int i = 0; i < num.length; i++) {
//            if (num[i] % 2 == 0)
//                System.out.print(num[i] + " ");
//        }

        for (int value : num) {
            if (value % 2 == 0)
                System.out.print(value + " ");
        }

        System.out.println();
        System.out.println("-----Odd numbers in the Array-----");

//        for (int i = 0; i < num.length; i++) {
//            if (num[i] % 2 != 0)
//                System.out.print(num[i] + " ");
//        }

        for (int value : num) {
            if (value % 2 != 0)
                System.out.print(value + " ");
        }
    }
}
