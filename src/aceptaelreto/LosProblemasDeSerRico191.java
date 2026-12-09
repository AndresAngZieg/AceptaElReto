package aceptaelreto;

import java.util.Scanner;

public class LosProblemasDeSerRico191 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine(); //Se vacía el enter en caso de haber un nextLine
        
        int nAcuarios;
        int litrosAcuario;
        int diferenciaAcuarios;
        int litros;
        while (casos-- > 0) {
            //Programa
            
            litros = 0;
            nAcuarios = in.nextInt();            
            litrosAcuario = in.nextInt();            
            diferenciaAcuarios = in.nextInt();
            
            for (int i = 0; i < nAcuarios; i++) {
                litros += litrosAcuario;
                litrosAcuario -= diferenciaAcuarios;
            }
            
            System.out.println(litros);
        }
    }

}
