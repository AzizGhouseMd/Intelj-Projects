import java.io.IOException;

public class DoWhile {

    public static void main(String[] args) throws IOException {

      /*

      Syntax for Do While loop
        do {
            // code block to be executed
        } while (condition);

      */


//        int i = 0;
//        do {
//            System.out.println("Number is " + i);
//            i++;
//        } while (i<=10);

//        char ch;
//
//        ch = 'a';
//        while (ch <= 'z'){
//            System.out.print(ch + "\t");
//            ch++;
//        }

        char ch;
        do{
            System.out.print("Press a key followed by Enter: ");
            ch = (char) System.in.read();
        }while (ch != 'q');


    }
}
