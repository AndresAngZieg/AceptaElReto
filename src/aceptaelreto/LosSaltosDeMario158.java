package aceptaelreto;

import java.util.Scanner;

public class LosSaltosDeMario158 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        
        int nMuros;
        int arriba;
        int abajo;
        int pos;
        int posAnterior;
        while (casos-- > 0) {
            arriba = 0;
            abajo = 0;
            nMuros = in.nextInt();
            posAnterior = in.nextInt();
            for (int i = 0; i < nMuros - 1; i++) {
                pos = in.nextInt();
                if (pos > posAnterior) {
                    arriba++;
                } else if (pos < posAnterior) {
                    abajo++;
                }
                posAnterior = pos;
            }
            System.out.println(arriba + " " + abajo);
        }
    }
}