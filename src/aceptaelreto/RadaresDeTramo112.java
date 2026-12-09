package aceptaelreto;

import java.util.Scanner;

public class RadaresDeTramo112 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //Declara las variables FUERA del while, inicializalas DENTRO.
        //Variables
        int metros;
        int kilometrosHoraMax;
        int segundos;
        double metrosSegundoMax;
        double metrosSegundo;
        double porciento20;
        while (true) { //<-----
            metros = in.nextInt();
            kilometrosHoraMax = in.nextInt();
            segundos = in.nextInt();

            if (metros == 0 && kilometrosHoraMax == 0 && segundos == 0) {
                break;
            }

            if (metros <= 0 || kilometrosHoraMax <= 0 || segundos <= 0) {
                System.out.println("ERROR");
                continue; //pasa a la sgt iteración del while ---->
            }
                        
            metrosSegundoMax = (kilometrosHoraMax * 1000) / (double)3600;
            metrosSegundo = metros / (double)segundos;
            porciento20 = metrosSegundoMax * 0.2;

            if (metrosSegundo > metrosSegundoMax) {
                if (metrosSegundo > (metrosSegundoMax + (double) porciento20)) {
                    System.out.println("PUNTOS");
                } else {
                    System.out.println("MULTA");
                }
            } else {
                System.out.println("OK");
            }
        }
    }
}