package aceptaelreto;

import java.util.Scanner;

public class AbuelasFalsas446 {
    
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        String nombreCorrecto;
        int numNombre;
        String nombre;
        boolean esFalsa;
        int contador;
        
        while (casos-- > 0) {
            nombreCorrecto = in.next();
            numNombre = in.nextInt();
            esFalsa = false;
            contador = 0;
            
            while (numNombre > 0) {
                nombre = in.next();
                if (numNombre != 1 && nombreCorrecto.equals(nombre)) {
                    esFalsa = true;
                }
                if (contador == 0 && nombreCorrecto.equals(nombre)) {
                    esFalsa = true;
                }
                if (numNombre == 1) {
                    if (nombreCorrecto.equals(nombre) && esFalsa == false) {
                        System.out.println("VERDADERA");
                    } else {
                        System.out.println("FALSA");
                    }
                }
                contador++;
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
