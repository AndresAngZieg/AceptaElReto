package aceptaelreto;

import java.util.Scanner;

public class TensionDescompensada506 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine(); //Se vacía el enter en caso de haber un nextLine
        
        
        int first;
        int last;
        while (casos-- > 0) {
            //Programa
            first = in.nextInt();
            in.next();
            last = in.nextInt();
            
            System.out.println((first >= last) ? "BIEN" : "MAL" );
        }
        
    }

}