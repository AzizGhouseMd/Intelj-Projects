public class StringInterpolation {
    public static void main(String args[]) {

        /* String interpolation in Java is a way to embed variable values directly into a string,
        making it easier to create formatted and dynamic strings. */
        String custName = "Aziz";
        String streetName = "Ramapuram";
        int age = 24;
        String city = "Chennai";
        String state = "Tamilnadu";
        String zipCode = "600089";
        String country = "India";

        System.out.println(String.format("Employee Details: name: %s, Age: %s, Address: %s, City: %s, State: %s" + " ZipCode: %s, Country: %s "
                , custName, age, streetName, city, state, zipCode, country));

    }
}
