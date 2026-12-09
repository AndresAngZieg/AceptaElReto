package aceptaelreto;

import java.util.Scanner;

public class Goteras216 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine(); //Se vacía el enter en caso de haber un nextLine
        
        int segundos = 0;
        int minutos = 0;
        int horas = 0;
        while (casos-- > 0) {
            //Programa
            segundos = in.nextInt();
            
            horas = segundos / 3600;
            segundos %= 3600;
            
            minutos = segundos / 60;
            segundos %= 60;
            
            System.out.printf("%02d:%02d:%02d\n", horas, minutos, segundos );
        }
    }

}
