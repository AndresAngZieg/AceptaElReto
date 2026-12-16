package aceptaelreto;

import java.util.Scanner;

public class AcasoHuboBuhosAca252 {
    
    private static String invertir(String frase) {
        return new StringBuilder(frase).reverse().toString();
        /*
        StringBuilder sb = new StringBuilder();
        for (int i = frase.length() -1; i >= 0; i--) {
            sb.append(frase.charAt(i));
        }
        return sb.toString();
        */
    }
    
    private static boolean esPalindromo(String frase) {
        frase = frase.replace(" ", ""); 
        return frase.equalsIgnoreCase(invertir(frase));
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String frase;
        
        while (!(frase = in.nextLine()).equals("XXX")) {          
            System.out.println((esPalindromo(frase)) ? "SI" : "NO");
        }
    }
}