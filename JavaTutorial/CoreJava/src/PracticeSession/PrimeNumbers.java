package PracticeSession;

public class PrimeNumbers {

    public static void main(String[] args) {

        int number = 18;

        int count = 0;



        for(int i = 2; i<=number; i++) {

            boolean prime = true;
            for (int j= 2; j<i; j++){
                if(i%2 == 0){
                    prime = false;
                    break;
                }
            }
            if (prime){
                System.out.println(i+" ");
                count++;
            }
        }

        System.out.println("Total prime numbers are: " + count );
    }
}
