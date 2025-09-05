public class ForEachLoop {
    public static void main(String[] args) {
        String[] projects  = {"Pluto","Paramount","GQE","VRT","MOPS"};

        for (String LtimindtreeProjects : projects){
            System.out.print(LtimindtreeProjects);
            System.out.print(",");
        }
        System.out.println("\n");

        int[] num = {20,1,22,55,101};
        for (int x: num){
            System.out.print(x);
            System.out.print(",");
        }

        System.out.println("\n");

        int sub = 0;
        for (int i=1; i<num.length;i++){
            sub = sub + num[i];
        }
        System.out.println("Sum of number in an array " + sub);

        int max = num[0];
        for (int i=0; i<num.length; i++ ){
            if (num[i] > max){
                max = num[i];
            }
        }
        System.out.println("Largest number in the array is : " + max);
    }
}
