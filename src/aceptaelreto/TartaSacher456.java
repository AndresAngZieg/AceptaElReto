package aceptaelreto;

import java.util.Scanner;

public class TartaSacher456 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine(); //Se vacía el enter en caso de haber un nextLine
        
        //Declara las variables FUERA del while, inicializalas DENTRO.
        //Variables

        int ancho;
        int alto;
        int minimo;
        int chocoPorTabla;
        int chocoPorTablaOriginal;
        int chocoNecesario;
        while (casos-- > 0) {
            //Programa
            chocoNecesario = 1;
            ancho = in.nextInt();
            alto = in.nextInt();
            minimo = in.nextInt();
            
            chocoPorTabla = ancho * alto;
            chocoPorTablaOriginal = chocoPorTabla;
            
            while(chocoPorTabla < minimo) {
                chocoNecesario++;
                chocoPorTabla += chocoPorTablaOriginal;
            }
            
            System.out.println(chocoNecesario);
        }
    }

}
