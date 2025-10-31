public class job06
{
    public static void main(String[] args)
    {
        String str = "Les choses que l'on possède finissent par nous posséder" ;
//definir notre String en tableau
        char[] array = str.toCharArray();
//on defini la longueur du tableau "array" en moins 1 (a l'envers) dans l'index i
        //on évite de faire dépasser la longueur du tableau en négatif car c'est impossible ( ex : array [0] - array [1] - array [2] mais array [-1] est impossible
        //donc l'index i doit etre supérieur ou égal à 0
        //on avance a l'envers sur la longueur du tab donc i--
        for (int i = array.length-1 ; i >= 0; i--) {
            //print la l'index i du tab array
            System.out.print(array[i]);
        }

    }
}
