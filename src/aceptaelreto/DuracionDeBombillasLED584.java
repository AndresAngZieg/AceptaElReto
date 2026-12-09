package aceptaelreto;

import java.util.Scanner;

public class DuracionDeBombillasLED584 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine(); //Se vacía el enter en caso de haber un nextLine

        //Declara las variables FUERA del while, inicializalas DENTRO.
        //Variables
        int horasLimite;
        int encendidosLimite;
        int estimacionHorasPorUso;
        
        int horas;
        int encendidos;

        while (casos-- > 0) {
            //Lógica
            horasLimite = in.nextInt();
            encendidosLimite = in.nextInt();
            estimacionHorasPorUso = in.nextInt();
            
            long resultado = encendidosLimite * estimacionHorasPorUso;
            
            if (resultado == horasLimite) {
                System.out.println("AMBAS");
            } else if (resultado > horasLimite) {
                System.out.println("HORAS");
            } else {
                System.out.println("MENOR");
            }
        }
    }
}