package OOPS;

class calculator {

    public int addition(int num1, int num2) {
        System.out.println("Addition of Two Numbers: ");
        return num1 + num2;
    }

    public int subtraction(int num1, int num2) {
        System.out.println("Subtraction of Two numbers: ");
        return num1 - num2;
    }

    public int multiply(int num1, int num2) {
        System.out.println("Multiplication of Two numbers: ");
        return num1 * num2;
    }

    public double division(double num1, double num2) {
        System.out.println("division of Two numbers: ");
        return num1 / num2;
    }


}

public class TelsukoMethods {

    public static void main(String[] args) {

        calculator calc = new calculator();
        int result = calc.addition(12, 10);
        System.out.println(result);

        calculator calc1 = new calculator();
        int result1 = calc1.subtraction(12, 10);
        System.out.println(result1);

        calculator calc2 = new calculator();
        int result2 = calc2.multiply(12, 10);
        System.out.println(result2);

        calculator calc3 = new calculator();
        double result3 = calc3.division(12, 10);
        System.out.println(result3);

    }
}
