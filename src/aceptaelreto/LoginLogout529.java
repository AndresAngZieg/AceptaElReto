package aceptaelreto;

import java.util.Scanner;

public class LoginLogout529 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine(); //Se vacía el enter en caso de haber un nextLine

        //Declara las variables FUERA del while, inicializalas DENTRO.
        //Variables
        String input;
        int usuarios;
        char letra;
        int max;
        
        while (casos-- > 0) {
            //Lógica
            input = in.next();
            usuarios = 0;
            max = usuarios; //0
            
            for (int i = 0; i < input.length(); i++) {
                letra = input.charAt(i);
                
                if (letra == 'I') {
                    usuarios++;
                    max = (usuarios >= max) ? usuarios : max;
                } else {
                    if (usuarios <= 0) {
                        max++;
                    } else {
                        usuarios--;
                    }
                }
            }
            System.out.println(max);
        }
    }

}
