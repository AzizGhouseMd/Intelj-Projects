import org.w3c.dom.ls.LSOutput;

class Employees{
    //This is a instantMethod
    public void name_of_employee(String name){
        System.out.println(String.format("Employee name is %s", name));
    }

    public void experience (String years){
        System.out.println(String.format("Current experience is %s",years));
    }

    public void State (String state){
        System.out.println(String.format("Current state is %s ", state));
    }
    // This is the static method
    public static void employeeSkill() {
        System.out.println(String.format("Skills i have %s", "Java"));
    }

}

public class InstantMethod {


        /*
        Instance Method: Methods that are called after instantiation of class or an object creation.
        It is most commonly used method type
        --> Instance methods are declared without "Static" keyword.
        --> They can access through an object of the class
        --> Instance method can access both  instance variables and static variables of the class.
         */
        public static void main(String[] args) {
            Employees emp1 = new Employees();
            emp1.name_of_employee("Aziz");
            emp1.experience("3");
            emp1.State("Andhra Pradesh");
            Employees.employeeSkill();

        }


}
