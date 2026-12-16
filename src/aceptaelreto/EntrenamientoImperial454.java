/*
package aceptaelreto;

import java.util.Scanner;

public class EntrenamientoImperial454 {
    
    private static String contadorDeEtapas (int capDistancia, int capDesnivel, int distancia, int desnivel, boolean esUltimoCero) {
        
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int capDistancia;
        int capDesnivel;
        int distancia;
        int desnivel;
        boolean esUltimoCero;
        
        while (in.hasNext()) {
            capDistancia = in.nextInt();
            capDesnivel = in.nextInt();
            esUltimoCero = false;
            while (true) { //cambiar el true
                distancia = in.nextInt();
                desnivel = in.nextInt();
                System.out.println(contadorDeEtapas(capDistancia, capDesnivel, distancia, desnivel, esUltimoCero));
            }
        }
    }

}

/*
2000 30
1000 0 1000 30 0 0
1900 40
1000 10 1000 20 0 0
5000 10
2000 7 2000 -10 0 8 0 0
1000 100
1100 0 0 0
*/


//NO FINALIZADO.