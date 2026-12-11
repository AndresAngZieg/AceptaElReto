package aceptaelreto;

import java.util.Scanner;

public class PersistenciaMultiplicativaDeLosNumeros182 {
    
    private static int nPasos(int n) {
        int digito;
        int multiplicacion;
        int cantidadPasos = 0;
        while (n / 10 != 0) {
            cantidadPasos++;
            multiplicacion = 1;
            while (n > 0) {
                digito = n % 10;
                multiplicacion *= digito;
                n /= 10;
            }
            n = multiplicacion;
        }
        return cantidadPasos;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        
        int n;
        
        while (casos-- > 0) {
            n = in.nextInt();
            System.out.println(nPasos(n));
        }
    }
}

/*
4
39
93
391
222
*/