import java.util.Scanner;

public class job04 {
    public static void main(String[] args) {

        String str = "Dans l'espace, personne ne vous entend crier";
        char[] array = str.toCharArray();
        // char[] array = {'D','a','n'};
        int count = 0;


        for ( int i = 0; i < array.length; i++ ) {
            count++;

            //correction pour enlever les espaces ect : if (i == ' ' || i == ',' || i == '' '){
            // continue ; }
            //total++;
        }

        System.out.println(count);

        }
    }
