package aceptaelreto;

import java.util.Scanner;

public class NumeroHyperpar165 {

    private static boolean esHyperPar(int n) {
        int digito;
        while (n > 0) {
            digito = n % 10;
            if (digito % 2 != 0) {
                return false;
            }
            n /= 10;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n;

        while ((n = in.nextInt()) >= 0) {
            System.out.println(esHyperPar(n) ? "SI" : "NO");
        }
    }
}
