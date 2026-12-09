package aceptaelreto;

import java.util.Scanner;


public class LasCalorias363 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        int consumidasPorEntreno;
        int numComidas;
        int caloriasPorComida;
        int caloriasTotal;
        int entrenos;
        
        while (true) {
            consumidasPorEntreno = in.nextInt();
            if (consumidasPorEntreno == 0) {
                break;
            }
            entrenos = 0;
            caloriasTotal = 0;
            numComidas = in.nextInt();
            while (numComidas-- > 0) {
                caloriasTotal += in.nextInt();
            }
            while (caloriasTotal > 0) {
                caloriasTotal -= consumidasPorEntreno;
                entrenos++;
            }
            System.out.println(entrenos);
        }
    }
}