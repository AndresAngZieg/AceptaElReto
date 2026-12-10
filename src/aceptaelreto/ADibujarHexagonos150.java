package aceptaelreto;

import java.util.Scanner;

public class ADibujarHexagonos150 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int lado;
        char fig;
        int espacio;
        int ladoInicial;

        while (true) {
            lado = in.nextInt();
            fig = in.next().charAt(0);
            if (lado == 0 && fig == '0') {
                break;
            }
            espacio = lado - 1;
            ladoInicial = lado;
            while (espacio >= 0) {
                for (int i = 0; i < espacio; i++) {
                    System.out.print(" ");
                }
                for (int i = 0; i < lado; i++) {
                    System.out.print(fig);
                }
                System.out.print("\n");
                espacio--;
                lado += 2;
            }
            lado -= 4;
            while (espacio + 2 < ladoInicial) {
                for (int i = 0; i < espacio + 2; i++) {
                    System.out.print(" ");
                }
                for (int i = 0; i < lado; i++) {
                    System.out.print(fig);
                }
                System.out.print("\n");
                espacio++;
                lado -= 2;
            }
        }
    }
}

/*
2 @
6 ]
5 *
3 +
0 0
*/
