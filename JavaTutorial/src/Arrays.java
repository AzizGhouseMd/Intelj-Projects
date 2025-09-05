import java.sql.SQLOutput;

public class Arrays {
    public static void main(String[] args) {

      /* Arrays are ordered, integer-indexed Collection of any object.
         Arrays are seen in curly brackets {}.
         Arrays indexing are starts from 0.

         Declaration of array
          int[] myArray; --> Declaration of array
          myArray = new int[5]; --> Creates an array of integers with 5 elements
          int[] myArray = {10, 20, 30, 40, 50}; --> An array with 5 elements */

        //--> Declaraing studentNames

        String[] studentNames = new String[]{"Aziz", "Ghouse", "Mohammed"};
        int[] studentAge = new int[]{10, 20, 30};

        //Creating Object to the array
        String[] studentSubject = new String[3];
        studentSubject[0] = "Maths";
        studentSubject[1] = "Science";
        studentSubject[2] = "Social";
        //Printing of array

        System.out.println(studentNames[1]);
        System.out.println(studentAge[2]);
        System.out.println(studentSubject.length);

    }

}
