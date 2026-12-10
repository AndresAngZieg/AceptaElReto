package aceptaelreto;

import java.util.Scanner;

public class MensajeSecreto551 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        String msj;
        int codigo;
        String decodificacion;
        
        while (in.hasNext() == true){
            msj = in.nextLine();
            decodificacion = "";
            for (int i = 0; i < msj.length();) {
                if (msj.charAt(i) == '1') {
                    codigo= (msj.charAt(i) - '0') * 100 + (msj.charAt(i + 1) - '0') * 10 + (msj.charAt(i + 2) - '0');
                    decodificacion += (char)codigo;
                    i += 3;
                } else {
                    codigo= (msj.charAt(i) - '0') * 10 + (msj.charAt(i + 1) - '0');
                    decodificacion += (char)codigo;
                    i += 2;
                }
            }
            System.out.println(decodificacion);
        }
    }
}
