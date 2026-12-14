package aceptaelreto;

import java.util.Scanner;

public class GalosRomanosYOtraGente334 {

    private static boolean esGalo(String nombre) {
        return nombre.endsWith("IX");
    }

    private static boolean esRomano(String nombre) {
        return nombre.endsWith("US") || nombre.endsWith("UM");
    }

    private static boolean esGodo(String nombre) {
        return nombre.endsWith("IC");
    }

    private static boolean esGriego(String nombre) {
        return nombre.endsWith("AS");
    }

    private static boolean esNormando(String nombre) {
        return nombre.endsWith("AF");
    }

    private static boolean esBreton(String nombre) {
        return nombre.endsWith("IS") || nombre.endsWith("OS") || nombre.endsWith("AX");
    }

    private static boolean esHispano(String nombre) {
        return nombre.endsWith("EZ");
    }

    private static boolean esIndio(String nombre) {
        return nombre.endsWith("A");
    }

    private static boolean esPicto(String nombre) {
        return nombre.startsWith("MAC");
    }

    private static String getOrigen(String nombre) {
        int contadorCoincidencias = 0;
        String origen = " ";
        if (esGalo(nombre)) {
            origen = "GALO";
            contadorCoincidencias++;
        } if (esRomano(nombre)) {
            origen = "ROMANO";
            contadorCoincidencias++;
        } if (esGodo(nombre)) {
            origen = "GODO";
            contadorCoincidencias++;
        } if (esGriego(nombre)) {
            origen = "GRIEGO";
            contadorCoincidencias++;
        } if (esNormando(nombre)) {
            origen = "NORMANDO";
            contadorCoincidencias++;
        } if (esBreton(nombre)) {
            origen = "BRETON";
            contadorCoincidencias++;
        } if (esHispano(nombre)) {
            origen = "HISPANO";
            contadorCoincidencias++;
        } if (esIndio(nombre)) {
            origen = "INDIO";
            contadorCoincidencias++;
        } if (esPicto(nombre)) {
            origen = "PICTO";
            contadorCoincidencias++;
        }

        if (contadorCoincidencias >= 2) {
            return "MULATO";
        } else if (contadorCoincidencias <= 0){
            return "PLUS ULTRA";
        } else {
            return origen;
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int casos = in.nextInt();
        in.nextLine();
        String nombre;
        while (casos-- > 0) { 
            nombre = in.nextLine();
            System.out.println(getOrigen(nombre));
        }
    }
}
/*
6
ASTERIX
SOPALAJO DE ARRIEREZ
AHIVA
MAC ABEO
MAC ASTERIX
CEBOLLINO
*/




/*
Galos: terminan en -ix: Astérix, Obélix, Panoramix, Idéfix, Asurancetúrix, Abraracúrcix, Caligulaminix.
Romanos: terminan en -us o -um: Caius Bonus, Gracolinus, Belicus, Nihablarum, Caius Rodrigus, Julius Pompilious, Caligula Minus.
Godos: terminan en -ic: Teóric, Histéric, Periféric, Clorhídric, Teleféric, Quiméric.
Griegos: terminan en -as: Plexiglás, Sopaconondas, Fuldeas.
Normandos: terminan en -af: Olaf Grosenbaf, Soldaf, Paf, Cinematograf, Pataf, Batiscaf, Epitaf, Complementaf, Mataf, Soldaf, Castaniaf.
Bretones: terminan en -is, -os o -ax: Espikininglis, Cassivellaumos, Bigbos, Buentórax, Relax, Furax, Ántrax, Danlax, Mustax.
Hispanos: terminan en -ez: Sopalajo de Arrierez, Sueltalamosca y Acelerez, Porrompompero y Fandanguez.
Indios: terminan en -a: Ahivá, Passayá, Dhalekanya, Fahazada, Majarahatha, Ermahana.
Pictos: empiezan por Mac: Mac Loch, Mac Abeo, Mac II, Mac Ariño, Mac Mini, Mac Ramé, Mac Uto, Mac Areto, Macario.
 */
