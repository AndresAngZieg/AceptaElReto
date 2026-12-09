package aceptaelreto;

import java.util.Scanner;

public class Ascensor156 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        int piso;
        int pisoAnterior;
        int distancia;
        while (true) {
            piso = 0;
            distancia = 0;
            pisoAnterior = in.nextInt();
            if (pisoAnterior < 0) {
                break;
            }
            while (true){
                piso = in.nextInt();
                if (piso < 0) {
                    break;
                }
                if (piso > pisoAnterior) {
                    distancia += piso - pisoAnterior;
                } else if (piso < pisoAnterior) {
                    distancia += pisoAnterior - piso;
                }
                pisoAnterior = piso;
            }
            System.out.println(distancia);
        }
    }
}