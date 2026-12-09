package aceptaelreto;

import java.util.Scanner;

public class ChiclesDeRegalo121 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int envoltoriosNecesarios;
        int chiclesRegalados;
        int chiclesIniciales;
        int chiclesComidos;
        int envoltoriosSobrantes;

        while (true) {
            envoltoriosNecesarios = in.nextInt();
            chiclesRegalados = in.nextInt();
            chiclesIniciales = in.nextInt();

            if (envoltoriosNecesarios == 0 && chiclesRegalados == 0 && chiclesIniciales == 0) {
                break;
            } else if (envoltoriosNecesarios <= chiclesRegalados && chiclesIniciales >= envoltoriosNecesarios) {
                System.out.println("RUINA");
            } else {
                chiclesComidos = chiclesIniciales;
                envoltoriosSobrantes = chiclesIniciales;

                while(envoltoriosNecesarios < envoltoriosSobrantes) {
                    chiclesComidos += chiclesRegalados;
                    envoltoriosSobrantes = (envoltoriosSobrantes - envoltoriosNecesarios) + chiclesRegalados;
                }

                System.out.println(chiclesComidos + " " + envoltoriosSobrantes);
            }
        }
    }
}