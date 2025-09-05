package OOPS;

import java.util.ArrayList;
import java.util.Arrays;

public class BroCode2DArrays {

    public static void main(String[] args) {

        //2D Array = An array where each element is an array
        //           useful for storing a matrix of data

        String[] cars = {"BMW","Audi","Ferrari"};
        String[] bikes = {"Pulsar", "Honda", "Hero"};


        String[][] vechiles = {cars, bikes, };

        for (String[] automotives : vechiles){
            for (String automotive : automotives ){
                System.out.print(automotive + " ");

            }
            System.out.println();
        }





    }
}
