package aceptaelreto;

import java.util.Scanner;

public class GregorioXIII355 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        int anho;

        while (casos-- > 0) {
            anho = in.nextInt();

            if ((anho % 4 == 0) && (anho % 100 != 0 || anho % 400 == 0)) {
                System.out.println(29);
            } else {
                System.out.println(28);
            }
        }
    }

}
