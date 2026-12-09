package aceptaelreto;

import java.util.Scanner;

public class LaLoteriaDeLaPenaAtletica219 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine(); //Se vacía el enter en caso de haber un nextLine

        int decimosDisponibles;
        int pares;
        int num;
        while (casos-- > 0) {
            //Programa
            decimosDisponibles = in.nextInt();
            pares = 0;
            for (int i = 0; i < decimosDisponibles; i++) {
                num = in.nextInt();
                if (num % 2 == 0) {
                    pares++;
                }
            }

            System.out.println(pares);
        }
    }

}
