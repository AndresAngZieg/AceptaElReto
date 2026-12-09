package aceptaelreto;

import java.util.Scanner;

public class LeyendoElDiccionario576 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //Declara las variables FUERA del while, inicializalas DENTRO.
        //Variables
        int tiempo;
        int definiciones;
        int input;
        int horas;
        int minutos;
        int segundos;
            
        while (true){
            //Lógica
            definiciones = 0;
            tiempo = in.nextInt();
            
            if (tiempo <= 0)
                break;
            
            
            horas = 0;
            minutos = 0;
            segundos = 0;
            
            do {
                input = in.nextInt();
                definiciones += input;
            } while(input != 0);
            
            segundos = tiempo * definiciones;
            
            if (segundos > 59) {
                minutos = segundos / 60;
                segundos %= 60;
                if (minutos > 59) {
                    horas = minutos / 60;
                    minutos %= 60;
                }
            }
            
            System.out.printf("%02d:%02d:%02d\n", horas, minutos, segundos);
        }
    }

}