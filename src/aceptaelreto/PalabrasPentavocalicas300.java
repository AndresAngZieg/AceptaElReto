package aceptaelreto;

import java.util.Scanner;

public class PalabrasPentavocalicas300 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine();
        
        boolean a, e, i, o, u;
        String palabra;
        while(casos-- > 0) {
            a = false;
            e = false;
            i = false;
            o = false;
            u = false;
            palabra = in.nextLine();
            for (int v = 0; v < palabra.length(); v++) {
                if (palabra.charAt(v) == 'a') {
                    a = true;
                } else if (palabra.charAt(v) == 'e') {
                    e = true;
                } else if (palabra.charAt(v) == 'i') {
                    i = true;
                } else if (palabra.charAt(v) == 'o') {
                    o = true;
                } else if (palabra.charAt(v) == 'u') {
                    u = true;
                }
            }
            System.out.println((a == true && e == true && i == true && o == true && u == true) ? "SI" : "NO");
        }
    }
}