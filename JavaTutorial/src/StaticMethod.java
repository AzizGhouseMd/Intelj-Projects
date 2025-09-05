public class StaticMethod {
    public static void main(String[] args) {
        /*
       --> Class is specification or a blueprint of how to provide some service
       --> Class has some exact specifications.
       --> Many objects can be created from the same class
       --> classes can contain methods, variables for an object.
       --> A class have subclasses too. that can inherit all or some of the
           characteristics of the class.
       --> Subclasses can also define their own methods and variables that are not part of ther superclass.

       Examples:
        >> Animals: Dogs, Cats, Birds, Monkeys,
        >> Vehicle: Cars, Buses, Bikes, Buses... etc.
         */

        /*
        Static methods can be call and executed without creating an object or
        instantiation of the main class
        --> Can be invoked directly via class name
         */

        //Call for static method
        name_of_car ("Audi");
        speed();
        Mileage();
        Model();
    }
    // Static method to get the name of car
    public static void name_of_car(String name) {
        System.out.println(String.format("My car is %s", name));
    }

    public static void speed(){
        System.out.println("My top speed is 200");
    }

    public static void Mileage(){
        System.out.println("My mileage is around 10kmph");
    }

    public static void Model (){
        System.out.println("My model number is Audi A8");
    }
}
