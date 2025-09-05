public class Palindrome
{
 //To check whether given string is palindrome or not
    //isPalindrome method takes a string as input

    public static void main (String[] args) {
        String original = "Azizghosue";
        // Here we have given boolean to check the given string is true is false
        boolean isPalindrome = isPalindrome(original);
        System.out.println("Is the String \"" + original + "\" a palindrome? " + isPalindrome );

        //  String reversed = new StringBuilder(str).reverse().toString();
        //  System.out.println(str.equals(reversed));
    }
    //This is method that is calling for the above function

    public static boolean isPalindrome(String original) {
         StringBuilder sb = new StringBuilder(original);
         String reversed = sb.reverse().toString();
         return original.equals(reversed);
    }
}

// Palindrome using loop

//public  static boolean isPalindrome(String Original) {
// int lenght = str.length();
// for(int i=0; i<lenght/2; i++){
//     if(str.charAt(i)! = str.charAt(length - i - 1)){
//         return false;
//     }
//    }
//       return true;
//}

//
//