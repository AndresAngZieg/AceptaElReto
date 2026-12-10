package aceptaelreto;

import java.util.Scanner;

public class TablerosDeAjedrez162 {

    private static String bordeHorizontal(int n) {
        String borde;
        borde = "|";
        for (int i = 0; i < 8 * n; i++) {
            borde += '-';
        }
        borde += '|';
        return borde;
    }

    private static String empiezaBlanco(int n, char fig) {
        String fila;
        fila = "|";
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < n; j++) {
                fila += ' ';
            }
            for (int j = 0; j < n; j++) {
                fila += fig;
            }
        }
        fila += '|';
        return fila;
    }

    private static String empiezaNegro(int n, char fig) {
        String fila;
        fila = "|";
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < n; j++) {
                fila += fig;
            }
            for (int j = 0; j < n; j++) {
                fila += ' ';
            }
        }
        fila += '|';
        return fila;
    }

    private static void printer(int n, char fig) {
        System.out.println(bordeHorizontal(n));
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println(empiezaBlanco(n, fig));
            }
            for (int j = 0; j < n; j++) {
                System.out.println(empiezaNegro(n, fig));
            }
        }
        System.out.println(bordeHorizontal(n));
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        while (true) {
            int n = in.nextInt();
            if (n == 0) {
                break;
            }
            char fig = in.next().charAt(0);

            printer(n, fig);
        }
    }
}
