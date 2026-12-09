package aceptaelreto;

import java.util.Scanner;

public class EnQueVolumen595 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine(); //Se vacía el enter
        int input; //Dato que entra

        while (casos-- > 0) {
            //Programa
            input = in.nextInt();
            
            System.out.println(input/ 100);
        }
    }

}
