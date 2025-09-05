import java.sql.SQLOutput;

public class ReverseString
{

    public static void main (String[] args)
    {
       String str = "Selenium";
       StringBuilder sb = new StringBuilder(str).reverse(); //Here the functionality whill work and string will get reversed
        System.out.println(sb);

    }
}

// Different method

// String reversed = new StringBuilder(String Name).reverse().toString();