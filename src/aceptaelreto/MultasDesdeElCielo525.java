package aceptaelreto;

import java.util.Scanner;

public class MultasDesdeElCielo525 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine(); //Se vacía el enter en caso de haber un nextLine

        //Declara las variables FUERA del while, inicializalas DENTRO.
        //Variables
        int inicioTramo1;
        int finTramo1;
        int inicioTramo2;
        int finTramo2;
        int apoyo;
        int apoyo2;
        while (casos-- > 0) {
            //Lógica
            inicioTramo1 = in.nextInt();
            finTramo1 = in.nextInt();
            inicioTramo2 = in.nextInt();
            finTramo2 = in.nextInt();
             
            if (inicioTramo1 > finTramo1) {
                apoyo = inicioTramo1;
                inicioTramo1 = finTramo1;
                finTramo1 = apoyo;
            }
            if (inicioTramo2 > finTramo2) {
                apoyo = inicioTramo2;
                inicioTramo2 = finTramo2;
                finTramo2 = apoyo;
            }
            
            if (inicioTramo1 > inicioTramo2) {
                apoyo = inicioTramo1;
                apoyo2 = finTramo1;
                inicioTramo1 = inicioTramo2;
                finTramo1 = finTramo2;
                inicioTramo2 = apoyo;
                finTramo2 = apoyo2;
            }
            
            if (finTramo1 > inicioTramo2) {
                System.out.println("SOLAPADOS");
            } else {
                System.out.println("SEPARADOS");
            }
        }
    }
}