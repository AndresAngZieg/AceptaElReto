package aceptaelreto;

import java.util.Scanner;

public class EntrenandoParaLaVueltaCiclista269 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        
        int km;
        int suma;
        int anteriores;

        while (casos-- > 0) {
            suma = 0;
            anteriores = 0;
            while (true) {
                km = in.nextInt();
                if (km == 0) {
                    break;
                }
                
                suma+= (km + anteriores) * 2;
                anteriores += km;
            }
            System.out.println(suma);
        }
    }
}