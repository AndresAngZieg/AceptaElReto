package aceptaelreto;

import java.util.Scanner;

public class Esgritura438 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int exclamacion;
        int letras;
        String mensaje;
        while (true) {
            mensaje = in.nextLine();
            if (mensaje.isEmpty()) {    //Soculción de google para evitar el bucle infinito. No soluciona nada pq llega al fin del fichero y no hay linea vacía antes de acabar
                break;
            }
            exclamacion = 0;
            letras = 0;
            for (int i = 0; i < mensaje.length(); i++) {
                if (mensaje.charAt(i) == '!') {
                    exclamacion++;
                } else if (mensaje.charAt(i) >= 65 && mensaje.charAt(i) <= 90 || mensaje.charAt(i) >= 97 && mensaje.charAt(i) <= 122) { //Existe la posibilidad de poner los chars en forma de 'A','Z','a' y 'z'; en lugar de usar los códigos ascii. 
                    letras++;
                }
            }
            System.out.println((letras < exclamacion) ? "ESGRITO" : "escrito");
        }
    }
}