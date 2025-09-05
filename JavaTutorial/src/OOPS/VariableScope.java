package OOPS;

public class VariableScope {

    static int a = 30; //Class Variable

    public static void main(String[] args) {

       int a = 10; //Local Variable
        System.out.println(a);
        Scope();
    }

    static void Scope(){
       int a = 20; //Local Variable
        System.out.println(a);

    }

}
