public class job07 {
    public static void main(String[] args) {

        String str = "Certaines choses changent, et d'autres ne changeront jamais." ;
        char[] array = str.toCharArray();
        //faire sortir le C de la boucle en commencant par 1
        for ( int x =  1 ; x < array.length;  x++) {
// imprimer le tableau
            System.out.print( array[x] );
        }
//imprimer une seule valeur du tableau 0 = C
        System.out.print( array[0]);



    }
}
