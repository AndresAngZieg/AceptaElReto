package aceptaelreto;

import java.util.Scanner;

public class AbuelasFalsas446 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        String nombreCorrecto;
        int numNombre;
        String nombre;
        boolean abuelaFalsa;
        int contadorDeCasos;

        while (casos-- > 0) {
            nombreCorrecto = in.next();
            numNombre = in.nextInt();
            abuelaFalsa = false;
            contadorDeCasos = 0; // Este contador es imprescindible para saber en que caso nos encontramos y poder comprobar que si solo hay un caso es una abuela falsa.

            while (numNombre > 0) {
                nombre = in.next();
                if (numNombre != 1 && nombreCorrecto.equals(nombre)) {
                    abuelaFalsa = true;
                }
                if (contadorDeCasos == 0 && nombreCorrecto.equals(nombre)) {
                    abuelaFalsa = true;
                }
                if (numNombre == 1) {
                    if (nombreCorrecto.equals(nombre) && !abuelaFalsa) {
                        System.out.println("VERDADERA");
                    } else {
                        System.out.println("FALSA");
                    }
                }
                contadorDeCasos++;
                numNombre--;
            }
        }
    }
}
/*
4
mireia 5 ximo vicente maria vicente mireia
juan 2 juan maria
ximo 1 ximo
vicente 4 ximo vicente maria vicente
 */
