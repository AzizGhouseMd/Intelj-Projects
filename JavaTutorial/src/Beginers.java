import java.io.IOException;
import java.sql.SQLOutput;

public class Beginers {
    public static void main(String[] args) throws IOException {

//            int ch;
//            System.out.print("Press a key followed by ENTER: ");
//
//            ch = (short) System.in.read(); // get a char
//
//        System.out.println("Your key is: " + ch);

//        int i;
//        byte b ;
//
//        b = 10;
//        i = b*b; // Cast is not needed because those values in int i;
//
//        b = 10;
//        b = (byte) (b*b); // Cast is need because we are using two values of byte so we need to cast byte.
//
//        char ch1 = 'a', ch2 = 'b';
//
//        ch1 = (char) (ch1 + ch2);
//
//        System.out.println(i + " " + b + " " + ch1 );

//        int i ;
//
//        for (i = 2; i < 8; i++){
//            System.out.println(i + "/2: " + i/2) ;
//          //  System.out.println(i + "/3: with fraction " + (double) i/3);
//        }
//          /*
//          If else Condition
//            */
//        char ch, answer = 'K';
//
//        System.out.println("Thinking of letter between A and Z");
//        System.out.println("Can you Guess it:  ");
//
//       ch = (char) System.in.read(); // To read the character we need to cast the type.
//
//        if (ch == answer) System.out.println("Right!!!");
//        else {
//            System.out.print("Sorry!!!, Your are ");
//            if (ch < answer) System.out.println("to low");
//            else System.out.println("You are High");
//        }

        /*
        If else if Ladder
         */

//        int x;
//        for (x=0; x<5; x++){
//            if (x==1)
//                System.out.println("X is one");
//            else if (x==2)
//                System.out.println("X is Two");
//            else if (x==3)
//                System.out.println("X is Three");
//            else
//                System.out.println("X is not between 1 and 4");
//        }

//        int i;
//
//        System.out.println("Press S to stop.");
//
//        for(i = 0; (char) System.in.read() != 'S' ; i++){
//            System.out.println("Pass # " + i);
//        }
        // We can increment outside the for loop
//        int i;
//        for (i = 0; i<10; ) {
//            System.out.println("Pass #" + i);
//            i++;
//        }

        // Loops with no body //
//
//            int i;
//            int sum = 1;
//            for (i = 1; i <= 5; sum += i++);
//            System.out.println( "Sum is " + sum);

//            int sum = 0;
//            int fact = 1;
//
//
//            for (int i = 1; i <= 5; i ++){
//                sum += i;
//                fact *= i;
//            }
//
//        System.out.println("Sum is : " + sum);
//        System.out.println("Factorial number is " + fact);
//
//        int e;
//        int result;
//
//        for (int i = 0; i < 10; i++){
//            System.out.print(i + "\t" );
//        }
//
//        char ch, ignore, answer = 'K';
//                do{
//                    System.out.println("I'm thinking of a number from A TO Z");
//                    System.out.print("Can you guess: ");

//                    // Read the character
//                    ch = (char) System.in.read();
//                    do {
//                        ignore = (char) System.in.read();
//                    }while (ignore != '\n');
//
//                    if (ch == answer) System.out.println("__Right Answer__");
//                    else {
//                        System.out.print("You are ");
//                        if (ch < answer) System.out.println("too low");
//                        else System.out.println("too high");
//                        System.out.println("Try Again!");
//                    }
//                }while (answer!= ch);


        // Use Continue

//        int i;
//        for (i = 0; i <= 100; i++){
//            if ((i%2) != 0) continue; System.out.println(i);
//        }

//        int score = 65;
//
//        String result = (score>= 70) ? "TRUE" : "FAIL";
//
//        System.out.println(result);

    }
}
