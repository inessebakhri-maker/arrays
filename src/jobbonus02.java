import java.util.Scanner;

public class jobbonus02 {
    public static void main(String[] args) {

        // 16
        // 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15
        // 4 = 4 , 8 , 12
        // 5 = 5 , 10 , 15
        // 7 = 7 , 14 ,
        // 9 = 9
        // 11 = 11

        String tab = " " ;
        char[] array = tab.toCharArray();
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un numero : ");
        int n = sc.nextInt();
//declarer une variable a vide
int result = 0;
        for (int i = 0; i < n; i++) {

            if ( i % 4 == 0 ) {
                //faire des modification sur la variable a vide
                result += i;

            }
            else if  ( i % 5 == 0 )
            {
                result += i;
            }
            else if ( i % 7 == 0 ) {
                result += i;
            }
            else if ( i % 9 == 0 ) {
                result += i;
            }
            else if ( i % 11 == 0 ) {
                result += i;
            }
        }
        //imprimer le resulat en dehors du for pour comprendre toutes les conditions dans notre result
        System.out.println(result);













    }
}
