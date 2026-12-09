package aceptaelreto;

import java.util.Scanner;

public class OrdenandoElArmario605 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String linea;
        int verano;
        int invierno;
        
        while (!(linea = in.nextLine()).equals(".")) {
            verano = 0;
            invierno = 0;
            for (int i = 0; i < linea.length() - 2; i += 2) {
                if (linea.charAt(i) == 'I') {
                    invierno++;
                } else if (linea.charAt(i) == 'V') {
                    verano++;
                }
            }
            if (invierno == verano) {
                System.out.println("EMPATE");
            } else if (invierno > verano) {
                System.out.println("INVIERNO");
            } else {
                System.out.println("VERANO");
            }
        }
    }

}
