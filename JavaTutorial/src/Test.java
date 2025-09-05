public class Test {


    public static void main(String[] args) {

        for(int i=0; i<10;){
            for(int j=0; j<10; ){
                for (int k=0; k<10; k+=2){
                    System.out.println(i+""+j+""+k);
                }
                j++;
            }
            i++;
        }
    }
}


