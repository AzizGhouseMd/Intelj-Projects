package Day1;

public class Operators {

    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        boolean x = true;
        boolean y = false;
        //Arithmetic operators + - * / %

        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        System.out.println("---------------------");

        //Relation Operators  < > =< => != ==
        System.out.println(a < b);
        System.out.println(a > b);
        System.out.println(a <= b);
        System.out.println(a >= b);
        System.out.println(a != b);
        System.out.println(a == b);
        System.out.println("---------------------");

        //Logical Operators &&, || , !

        System.out.println(x && y);
        System.out.println(x || y);
        System.out.println(!x);
        System.out.println(!y);
        System.out.println("---------------------");

        //Increment and Decrement ++ --

        a++;
        System.out.println(a);
        b--;
        System.out.println(b);
        System.out.println("---------------------");

        //Assignment = += *= /=
       // System.out.println(a=b);
        a+=5;
        System.out.println(a);
        a*=10;
        System.out.println(a);
        b-= 5;
        System.out.println(b);
        b/=5;
        System.out.println(b);

        System.out.println("---------------------");




    }
}
