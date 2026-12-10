package aceptaelreto;

import java.util.Scanner;

public class ConanDoyleYSeanConnery611 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        final int anoDef = Integer.MAX_VALUE;

        int anoCondecoracion;
        int numObras;
        int anoObra;
        String nombreObra;

        int superCounter;
        int numObrasInicio;

        String obraResultado;
        int anoObraAnterior;

        while (in.hasNextInt()) {
            superCounter = 0;
            obraResultado = "";
            anoObraAnterior = anoDef;

            anoCondecoracion = in.nextInt();
            in.nextLine();
            numObras = in.nextInt();
            numObrasInicio = numObras;
            while (numObras-- > 0) {
                anoObra = in.nextInt();
                nombreObra = in.nextLine();
                if (anoObra >= anoCondecoracion) {
                    superCounter++;
                    if (anoObra < anoObraAnterior) {
                        anoObraAnterior = anoObra;
                        obraResultado = nombreObra;
                    }
                }
            }

            if (superCounter >= numObrasInicio) {
                System.out.println("TODAS");
            } else if (superCounter == 0) {
                System.out.println("NINGUNA");
            } else {
                System.out.println(obraResultado.substring(1));
            }
        }
    }
}

/*
1902
3
1892
1905
1902

1902 Connan Doyle
3
1892 Las aventuras de Sherlock Holmes
1905 El retorno de Sherlock Holmes
1902 El sabueso de los Baskerville

2000 Sean Connery
3
1989 Indiana Jones y la ultima cruzada
1963 Desde Rusia con amor
1987 Los intocables de Eliot Ness

2000 Sean Connery
3
2989 Indiana Jones y la ultima cruzada
2963 Desde Rusia con amor
2987 Los intocables de Eliot Ness
 */
