package aceptaelreto;

import java.util.Scanner;

public class LaFarsanteDeMaryPoppins372 {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        
        String palabra;
        String resultado;
        boolean mayuscula = false;
        char inicio;
        
        while (casos-- > 0) {
            sb.setLength(0);
            palabra = in.next();
            mayuscula = false;
            resultado = "";
            if (Character.isUpperCase(palabra.charAt(0)))  {
                mayuscula = true;
            }
            
            for (int i = palabra.length() -1; i >= 0; i--) {
                resultado = sb.append(palabra.charAt(i)).toString();
            }
            
            if (mayuscula) {
                inicio = Character.toUpperCase(resultado.charAt(0));
                resultado = resultado.toLowerCase();
                resultado = resultado.substring(1);
                System.out.println(inicio + resultado);
            } else {
                System.out.println(resultado);
            }
        }
    }
}

/*
4
supercalifragilisticoespialidoso
Mary
Cebolla
Oso
*/