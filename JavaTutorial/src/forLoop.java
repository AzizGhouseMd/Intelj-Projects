public class forLoop {
    public static void main(String[] args) {
//        for (initialization; condition; update) {
//            // code block to be executed
//        }
        // Loop from 0 to 4

     //   --> Looping is a sequence of instructions that is continually repeated until a
        //    certain condition reached.
//
    double num, sroot, rerr;

    for (num = 1.0; num < 100.0; num++){
        sroot = Math.sqrt(num);
        System.out.println("Square of  "+ num + " is "+ sroot);

        rerr = num - (sroot * sroot);
        System.out.println("Rounding the number : "+ rerr);
        System.out.println();
    }


    }
}
