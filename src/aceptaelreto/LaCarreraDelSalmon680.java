package aceptaelreto;

import java.util.Scanner;

public class LaCarreraDelSalmon680 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();

        int recorridoTotal;
        int avance;
        int retroceso;
        int ciclo;
        while (casos-- > 0) {
            recorridoTotal = in.nextInt();
            avance = in.nextInt();
            retroceso = in.nextInt();

            if (avance >= recorridoTotal) {
                System.out.println(1);
            } else if (avance < recorridoTotal && avance > retroceso) {
                ciclo = (recorridoTotal - retroceso) / (avance - retroceso);
                System.out.println(((recorridoTotal - retroceso) % (avance - retroceso) == 0) ? ciclo : ciclo + 1);
            } else {
                System.out.println("IMPOSIBLE");
            }
        }
    }
}
