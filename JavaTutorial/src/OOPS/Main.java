package OOPS;

public class Main {

    public static void main(String[] args) {

        String specsOfCar = car("Audi", "A8", "HighEnd");
        String specsOfCar1 = car1("BMW", "X1", "LowEnd");

        System.out.println(specsOfCar);
        System.out.println(specsOfCar1);

    }

    static String car(String brand){

        return brand + " car";
    }

    static String car(String brand, String Model){

        return   brand + " " + Model + " car";
    }

    static String car(String brand, String Model, String End){

        return   brand + " " + Model + " " + End + " car";
    }

    static  String car1(String brand){

        return brand + " car";
    }

    static String car1(String brand, String Model){

        return   brand + " " + Model + " car";
    }

    static String car1(String brand, String Model, String End){

        return   brand + " " + Model + " " + End + " car";
    }


}

