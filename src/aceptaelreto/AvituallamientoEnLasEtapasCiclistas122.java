package aceptaelreto;

import java.util.Scanner;

public class AvituallamientoEnLasEtapasCiclistas122 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        int alturaA;
        int alturaB;
        boolean hayPuntoDeAvituallamiento;
        int puntoAvituallamiento;
        int kmsLlanosPorDelante;
        int km;
        int inicioActual;
        int kmsActuales;
        while (true) {
            hayPuntoDeAvituallamiento = false;
            km = 0;
            kmsLlanosPorDelante = 0;
            alturaA = in.nextInt();
            puntoAvituallamiento = 0;
            inicioActual = 0;
            kmsActuales = 0;
            
            if (alturaA == -1) {
                break;
            }
            
            do {
                alturaB = in.nextInt();
                if (alturaA == alturaB) {
                    hayPuntoDeAvituallamiento = true;
                    if (kmsActuales == 0) {
                        inicioActual = km;
                    }
                    kmsActuales++;
                    if (kmsActuales > kmsLlanosPorDelante) {
                        puntoAvituallamiento = inicioActual;
                        kmsLlanosPorDelante = kmsActuales;
                    }
                } else {
                    kmsActuales = 0;
                }
                alturaA = alturaB;
                km++;
            } while (alturaB != -1);
            
            if (hayPuntoDeAvituallamiento == false) {
                System.out.println("HOY NO COMEN");
            } else {
                System.out.println( puntoAvituallamiento + " " + kmsLlanosPorDelante);
            } 
        }
    }
}