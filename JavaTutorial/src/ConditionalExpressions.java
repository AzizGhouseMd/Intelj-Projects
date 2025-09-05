public class ConditionalExpressions {

    public static void main(String[] args) {
//        T && T == T,   T || F = T
//        T && F == F,   F || T = T
//        F && T == F,
//       == is equal to, =! is not equal to

        //AND Statement Example
//        int marks = 56;
//
//        if (marks == 100 ){
//            System.out.println("You are the Top Student");
//        } else if (marks >= 80 && marks < 99){
//            System.out.println("You are 2nd Class student");
//        } else if (marks >= 50 && marks < 79){
//            System.out.println("You are 3rd class student");
//        } else {
//            System.out.println("You are Failed");
//        }
//
        // OR Statement example

        int age = 90;
        double salary = 5700.0;

        if (salary >= 50000 || age >= 65){
            System.out.println("You can start saving");
        }else {
            System.out.println("You need to earn more");
        }

    }
}
