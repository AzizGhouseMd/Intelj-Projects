public class ConstructorMethod101 {

    public ConstructorMethod101(){
        System.out.println("This is a constructor method");
    }

    public void InstanceMethod() {
        System.out.println("This is a instance Method");
    }
}

class ConstructorExample{

    public static void main (String[] args) {
        ConstructorMethod101 method1 = new ConstructorMethod101();
        method1.InstanceMethod();
    }
}


   /*
        Constructor method is a default method of the class that will be run at the time
        when the object is created or instantiated.
        Constructor method is used to declare default behaviour for all objects.
        Constructor name must have same as its class name.
        There are two types of constructors
          --> Default constructor (no-arg constructor)
          --> Parameterized constructor
    */