package aceptaelreto;

import java.util.Scanner;

public class EntrenamientoImperial454 {

    private static String contadorDeEtapas(int capDistancia, int capDesnivel) {
        Scanner in = new Scanner(System.in);
        int capDistanciaOg = capDistancia;
        int capDesnivelOg = capDesnivel;
        
        int distancia;
        int desnivel;
        int jornadas = 0;
        while (true){
            distancia = in.nextInt();
            desnivel = in.nextInt();
            if (distancia == 0 && desnivel == 0) {
                //el return
            }
            
            while (capDistancia > 0 && capDesnivel > 0) {
                if (desnivel < 0) {
                    desnivel = 0;
                }
                if (distancia < 0) {
                    distancia = 0;
                }
                capDistancia -= distancia;
                capDesnivel -= desnivel;
                if (capDistancia >= 0 && capDesnivel >= 0) {
                    capDistancia = capDistanciaOg;
                    capDesnivel = capDesnivelOg;
                    jornadas++;
                } else if (capDistancia < 0 && capDesnivel < 0) {
                    return "DESTITUIDO";
                }
                jornadas++;
            }
        }
        
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int capDistancia;
        int capDesnivel;
        int distancia;
        int desnivel;

        while (in.hasNext()) {
            capDistancia = in.nextInt();
            capDesnivel = in.nextInt();
            System.out.println(contadorDeEtapas(capDistancia, capDesnivel));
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
