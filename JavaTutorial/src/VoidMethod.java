public class VoidMethod {
    public static void main(String[] args) {

        /*
        Methods are collections of statements grouped together to perform an operation.
        Methods are used to bundle one or more repeatable statements into a single unit.

        In Void method we need to give output in the method which we are calling.
         In main method we need to give the input
        */

    greet("aziz");
    greet("Bhavani");

    }
    public static void greet(String name){

        System.out.println(String.format("Hello, %s", name));
        return;
    }
}
