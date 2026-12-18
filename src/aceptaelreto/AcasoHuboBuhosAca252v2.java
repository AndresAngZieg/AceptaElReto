package aceptaelreto;

import java.util.Scanner;

public class AcasoHuboBuhosAca252v2 {

    private static boolean esPalindromo(String frase) {
        frase = frase.toLowerCase();
        int i = 0;
        int j = frase.length() - 1;
        while (i < j) {
            while (i < j && frase.charAt(i) == ' ') {
                i++;
            }
            while (i < j && frase.charAt(j) == ' ') {
                j--;
            }
            if (i < j) {
                if (frase.charAt(i) != frase.charAt(j)) {
                    return false;
                }
                i++;
                j--;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String frase;

        while (!(frase = in.nextLine()).equals("XXX")) {
            System.out.println(esPalindromo(frase) ? "SI" : "NO");
        }
    }
}


/*
Acaso hubo buhos aca
Querido muerto esta tarde llegamos
XXX
*/
