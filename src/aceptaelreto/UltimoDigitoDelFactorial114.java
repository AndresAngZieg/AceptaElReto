package aceptaelreto;

import java.util.Scanner;

public class UltimoDigitoDelFactorial114 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine(); //Se vacía el enter en caso de haber un nextLine

        //Declara las variables FUERA del while, inicializalas DENTRO.
        //Variables
        int num;
        int factorial;
        while (casos-- > 0) {
            //Lógica
            num = in.nextInt();
            for (int i = num - 1; i > 1; i--) {
                num *= i;
            }
            
            System.out.println(num);
        }
    }

}
