package aceptaelreto;

import java.util.Scanner;

public class EsMatrizIdentidad151 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        int numeroDeFilas;
        int numero;
        boolean correcto;
        while (true) {
            correcto = true;
            numeroDeFilas = in.nextInt();
            if (numeroDeFilas == 0) {
                break;
            }
            for (int i = 0; i < numeroDeFilas; i++) { 
                for (int j = 0; j < numeroDeFilas; j++) {
                    numero = in.nextInt();
                    if ((i == j && numero != 1) || (i != j && numero != 0)) {
                        correcto = false;
                    }
                }
            }
            if (correcto) {
                System.out.println("SI");
            } else {
                System.out.println("NO");
            }
        }
    }
}