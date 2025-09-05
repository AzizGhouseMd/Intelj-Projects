package OOPS;

class vechile {

    int passengers;
    int fuelCapacity;
    int kmph;
}

public class classFundamentals {
    public static void main(String[] args) {
        int range;
        //General form of a class
        vechile minicar = new vechile();
        minicar.passengers = 4;
        minicar.fuelCapacity = 40;
        minicar.kmph = 20;

        range = minicar.fuelCapacity * minicar.kmph;

        System.out.println("A Minicar can carry " + minicar.passengers + " members with a range of " + range);

    }
}


/*
--> A class is a template that defines the form of an object.
--> It specifies both the data and the code that will operate on that data.
--> Java uses a class specification to construct objects.
--> Objects are instances of a class.
--> a class is a logical abstraction
-->  the methods and variables that constitute a class are called members of the class.
--> The data members are also referred to as instance variables

    class classname {
 // declare instance variables
        type var1;
        type var2;
 // ...
        type varN;
 // declare methods
 type method1(parameters) {
 // body of method
 }
 type method2(parameters) {
 // body of method
 }
 // ...
 type methodN(parameters) {
 // body of method
 }
}
 */