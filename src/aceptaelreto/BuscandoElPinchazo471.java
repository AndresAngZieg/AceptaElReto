package aceptaelreto;

import java.util.Scanner;

public class BuscandoElPinchazo471 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine(); //Se vacía el enter en caso de haber un nextLine

        //Declara las variables FUERA del while, inicializalas DENTRO.
        //Variables
        int pinchazo;
        int inicio;
        while (casos-- > 0) {
            //Lógica
            pinchazo = in.nextInt();
            inicio = in.nextInt();

            pinchazo -= inicio;
            inicio = 0;
            
            pinchazo = (pinchazo > 360) ? pinchazo - 360 : pinchazo;
            pinchazo = (pinchazo < 0) ? pinchazo + 360 : pinchazo;
            

            if (pinchazo == 0 || pinchazo == 360 || pinchazo == 180) {
                System.out.println("DA IGUAL");
            } else if (pinchazo < 180) {
                System.out.println("DESCENDENTE");
            } else {
                System.out.println("ASCENDENTE");
            }
        }
    }
}