package forza4;

import java.util.ArrayList;
import java.util.List;

/** Un aiuto per i computer: le colonne in cui si può giocare. */
class Colonne {
    private Colonne() {
    }

    /** Le colonne valide adesso, da sinistra a destra. */
    static List<Integer> valide(Forza4 partita) {
        List<Integer> l = new ArrayList<>();
        for (int c = 0; c < Forza4.COLONNE; c++) {
            if (partita.isValida(c)) {
                l.add(c);
            }
        }
        return l;
    }
}