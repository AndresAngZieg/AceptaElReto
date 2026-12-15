package aceptaelreto;

import java.util.Scanner;

public class LaFiestaAburrida117 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine(); //Se vac�a el enter
        String nombre;

        while (casos-- > 0) {
            //Programa
            in.next();// Como solo lee una palabra grabo la primera palabra y luego la sustituyo en la segunda.
            nombre = in.next();

            System.out.println("Hola, " + nombre);

        }
    }

}
