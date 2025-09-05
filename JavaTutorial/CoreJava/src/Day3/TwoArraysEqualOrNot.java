package Day3;

import java.util.Arrays;

public class TwoArraysEqualOrNot {

    public static void main(String[] args){

        int num1[] = {1,2,3,4};
        int num2[] = {1,3,4};

        //1st Approach

//        boolean status = Arrays.equals(num1, num2);
//
//        if (status= true)
//            System.out.println("Arrays are Equal");
//        else
//            System.out.println("Arrays are Not Equal");

        //2nd Approach

        boolean status = true;

        if (num1.length == num2.length){

            for (int i = 0; i < num1.length; i++)
            {
                if(num1[i] != num2[i]){
                    status = false;
                }
            }
        }
        else
            status = false;

        if (status == true)
            System.out.println("Arrays are Equal");
        else
            System.out.println("Arrays are not Equal");
    }

}
