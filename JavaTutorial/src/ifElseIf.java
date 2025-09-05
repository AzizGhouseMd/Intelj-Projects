public class ifElseIf {
    public static void main(String[] args) {
//        if (condition1) {
//                block of code to be executed if condition1 is true
//        } else if (condition2) {
//               block of code to be executed if condition1 is false and condition2 is true
//        } else {
//               block of code to be executed if both condition1 and condition2 are false
//        }

        int a = 10;
        if(a<0) {
            System.out.println( a + " is a negative number");
        }else if (a>=0) {
            System.out.println(a + " is a postive number");
        }
        else {
            System.out.println(a + " is netural number");
        }
    }
}
