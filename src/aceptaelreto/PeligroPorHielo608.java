package aceptaelreto;

import java.util.Scanner;

public class PeligroPorHielo608 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        int casos;
        int num;
        int contadorAlarma;
        boolean superaSeis;
        while(true) {
            contadorAlarma = 0;
            superaSeis = true;
            casos = in.nextInt();
            if (casos <= 0) {
                break;
            }
            
            for (int i = 0; i < casos; i++) {
                num = in.nextInt();
                if (num <= 4 && superaSeis) {
                    contadorAlarma++;
                    superaSeis = false;
                } else if (num > 6) {
                    superaSeis = true;
                }
            }
            
            System.out.println(contadorAlarma);
        }
    }
}