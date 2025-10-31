public class job05 {
    public static void main(String[] args) {

        String str = "On n’est pas le meilleur quand on le croit mais quand on le sait";

        char[] array = str.toCharArray();
        int count1 = 0;
        int count2 = 0;

        for (char i : str.toCharArray()) {
            if ((i == 'i') || (i == 'a') || (i == 'e') || (i == 'o') || (i == 'u') || (i == 'y') || (i== 'O') ) {
                count1++;
            } else if ((i == ' ') || (i == '’')) {
            }



                else {
                    count2++;
                }

        }
        System.out.println(" consonnes " + count2);
        System.out.println(" voyelles " + count1 );
}



}

