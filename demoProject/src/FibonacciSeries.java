public class FibonacciSeries {
    public static void main(String[] args){
        int n = 10, num1 = 0, num2 = 1;

        System.out.println("Fibonaaci Series :  "+ num1 + "," + num2 );

        for(int i=2; i<2 ; i++){
            int num3 = num1 + num2;
            System.out.println("," + num3);
            num1 = num2;
            num2 = num3;


        }
    }

}
