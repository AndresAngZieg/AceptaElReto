package aceptaelreto;

import java.util.Scanner;

public class ChiclesDeRegalo121 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int envoltoriosNecesarios;
        int chiclesRegalados;
        int chiclesIniciales;
        int chiclesComidos;
        int envoltoriosTotales;
        int resto;
        int division;
        int sumarChicles;

        while (true) {
            envoltoriosNecesarios = in.nextInt();
            chiclesRegalados = in.nextInt();
            chiclesIniciales = in.nextInt();
            division = 0;
            resto = 0;
            sumarChicles = 0;
            chiclesComidos = 0;
            sumarChicles = 0;
            
            if (envoltoriosNecesarios == 0 && chiclesRegalados == 0 && chiclesIniciales == 0) {
                break;
            } else if (envoltoriosNecesarios <= chiclesRegalados && chiclesIniciales >= envoltoriosNecesarios) {
                System.out.println("RUINA");
            } else {
                chiclesComidos = chiclesIniciales;
                do {
                    division = chiclesIniciales / envoltoriosNecesarios;
                    resto = chiclesIniciales % envoltoriosNecesarios;
                    sumarChicles = division * chiclesRegalados;
                    
                    chiclesComidos += sumarChicles;
                    
                    envoltoriosTotales = sumarChicles + resto;
                    chiclesIniciales = envoltoriosTotales;
                } while (envoltoriosTotales >= envoltoriosNecesarios);
                
                System.out.println(chiclesComidos + " " + envoltoriosTotales);
            }
        }
    }
}

/*
                contador = 0;
                envoltoriosRestantes = 0;
                
                // Mientras los chicles que tengo m�s los envoltorios
                // que no pude intercambiar en pasos anteriores
                // sean >= que los envoltorios que me hacen falta
                // para hacer un intercambio, sigo trabajando.
                while (chicles + envoltoriosRestantes >= envoltorios){
                    contador += chicles;
                    chiclesAnterior = chicles;
                    
                    chicles = (chicles + envoltoriosRestantes) / envoltorios * regalo;
                    envoltoriosRestantes = (chiclesAnterior + envoltoriosRestantes) % envoltorios;
                }
                contador += chicles;
                envoltoriosRestantes += chicles;
                
                System.out.println(contador + " " + envoltoriosRestantes);
*/


//Si el input es 5 0 10, el programa da 10 0 y debr�a dar 10 10
