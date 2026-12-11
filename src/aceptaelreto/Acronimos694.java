package aceptaelreto;

import java.util.Scanner;


public class Acronimos694 {
    
    private static String getAcronimo(String frase) {
        Scanner in = new Scanner(frase);
        String palabra;
        StringBuilder sb = new StringBuilder();
        
        while (in.hasNext()) {
            palabra = in.next();
            if (Character.isUpperCase(palabra.charAt(0))) {
                sb.append(palabra.charAt(0));
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine();
        
        while (casos-- > 0) {
            System.out.println(getAcronimo(in.nextLine()));
        }
    }

}

/*
4
Light Amplification by Stimulated Emission of Radiation
Objeto Volador NO Identificado
Tren Articulado Ligero GOICOECHEA ORIOL
United Nations Educational Scientific and Cultural Organization
*/