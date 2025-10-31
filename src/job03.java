import java.util.Scanner;

public class job03

{
    public static void main(String[] args)
    {//afficher les voyelles
        String str = "I'm sorry Dave I'm afraid I can't do that" ;
        char[] array = str.toCharArray();
        for (char c : array) {

            if ((c == 'i') || (c == 'a') || (c == 'e') || (c == 'o') || (c == 'u') || (c == 'y' )|| (c== 'I'))
            {
                System.out.print(c);

            }

        }


    }
}
