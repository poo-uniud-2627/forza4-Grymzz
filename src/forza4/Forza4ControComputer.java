package forza4;

import java.util.Random;
import java.util.Scanner;

/** Forza 4 nel terminale: voi siete ROSSO e cominciate, il computer è GIALLO. */
public class Forza4ControComputer {

    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        Random caso = new Random();
        Computer computer = scegliComputer(tastiera, caso);

        Forza4 partita = new Forza4();
        Cronaca cronaca = new Cronaca();      

        while (!partita.isFinita()) {
            stampa(partita);
            Disco chi = partita.getTurno();         
            int colonna;
            if (chi == Disco.ROSSO) {
                colonna = chiediColonna(tastiera, partita);
            } else {
                colonna = computer.scegli(partita);
                System.out.println("Il computer gioca la colonna " + colonna);
            }
            partita.gioca(colonna);
            cronaca.aggiungi(chi, colonna);    
        }

        stampa(partita);
        System.out.println(partita.getVincitore() == null ? "Pari." : "Ha vinto " + partita.getVincitore() + ".");
        System.out.println("La cronaca:");
        for (String riga : cronaca.getRighe()) {
            System.out.println("  " + riga);
        }
    }

    /** Fa scegliere il computer; i numeri validi sono gli unici accettati. */
    private static Computer scegliComputer(Scanner tastiera, Random caso) {
        System.out.println("Contro quale computer volete giocare?");
        System.out.println("  1: prima colonna valida");
        System.out.println("  2: colonna a caso");
        System.out.println("  3: distratto con la prima colonna valida");
        System.out.println("  4: distratto con la colonna a caso");
        while (true) {
            System.out.print("Scelta: ");
            String s = tastiera.nextLine().strip();
            switch (s) {
                case "1": return new PrimaColonna();
                case "2": return new ColonnaACaso(caso);
                case "3": return new Distratto(new PrimaColonna(), caso);
                case "4": return new Distratto(new ColonnaACaso(caso), caso);
                default: System.out.println("Scrivete un numero da 1 a 4.");
            }
        }
    }

    /** Chiede la colonna finché non è valida (anche se si scrive del testo). */
    private static int chiediColonna(Scanner tastiera, Forza4 partita) {
        while (true) {
            System.out.print("Tocca a voi (ROSSO): colonna da 0 a 6: ");
            String s = tastiera.nextLine().strip();
            try {
                int colonna = Integer.parseInt(s);
                if (partita.isValida(colonna)) {
                    return colonna;
                }
            } catch (NumberFormatException e) {
                // cade sotto: messaggio e di nuovo
            }
            System.out.println("Non si può giocare in quella colonna: di nuovo.");
        }
    }

    /** La griglia, con la riga in alto per prima (la riga 0 è quella in basso). */
    private static void stampa(Forza4 partita) {
        System.out.println();
        for (int r = Forza4.RIGHE - 1; r >= 0; r--) {
            StringBuilder riga = new StringBuilder("|");
            for (int c = 0; c < Forza4.COLONNE; c++) {
                Disco d = partita.get(r, c);
                riga.append(d == null ? " . " : d == Disco.ROSSO ? " R " : " G ");
            }
            System.out.println(riga.append("|"));
        }
        System.out.println("  0  1  2  3  4  5  6");
    }
}