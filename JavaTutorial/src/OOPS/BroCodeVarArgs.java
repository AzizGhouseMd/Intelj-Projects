package OOPS;

public class BroCodeVarArgs {

    public static void main(String[] args) {


        System.out.println(add(1, 2, 4, 5));

    }
        static int add(int... numbers){

        int sum = 0;
        for (int number : numbers){
            sum += number;
        }
            return sum;
        }
}
