public class StringMethod {
    public static void main(String[] args) {

        /* In String method we need to give output  in main */
        /* And then we need call the method */

        System.out.println(greet("Aziz"));

        //Method that return the String Values
    }
    public static String greet(String name){
        return String.format("Hello, %s , Welcome to Pluto. ", name);
    }
}
