package forza4;

import java.util.ArrayList;
import java.util.List;

/** La cronaca di una partita: una riga per ogni disco giocato, con il colore e la colonna. */
public class Cronaca {
    private final List<String> righe = new ArrayList<>();

    /**
     * Aggiunge la riga di una mossa, nella forma «ROSSO 3».
     * Se disco è null lancia IllegalArgumentException.
     */
    public void aggiungi(Disco disco, int colonna) {
        if (disco == null) {
            throw new IllegalArgumentException("disco null");
        }
        righe.add(disco + " " + colonna);
    }

    /** Le righe scritte fin qui, in una lista nuova: cambiarla non cambia la cronaca. */
    public List<String> getRighe() {
        return List.copyOf(righe);
    }
}