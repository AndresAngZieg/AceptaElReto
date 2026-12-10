package aceptaelreto;

import java.util.Scanner;

public class LasDimensionesDelPuzzle402 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int piezas;
        int divisor;
        int ladoMayor;
        while (true) {
            piezas = in.nextInt();
            if (piezas == 0) {
                break;
            }
            divisor = (int) Math.sqrt(piezas);
            while (piezas % divisor != 0) {
                divisor--;
            }
            ladoMayor = piezas / divisor;
            System.out.println(ladoMayor);
        }
    }
}
