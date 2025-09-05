public class GallonToLiterTable {
    public static void main(String[] args) {

        int counter;

        counter=0;
        for(double i=1; i<=50; i++){
          double  j= i * 3.7854;
            System.out.println(i + " gallons is " + j + " literals." );
            counter++;

            if(counter==5){
                System.out.println();
                counter=0;
            }
        }
    }
}
