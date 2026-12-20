package forza4;

import java.util.List;
import java.util.Random;

/** Il computer che sceglie a caso fra le colonne valide. */
public class ColonnaACaso implements Computer {
    private final Random caso;

    public ColonnaACaso(Random caso) {
        this.caso = caso;
    }

    @Override
    public int scegli(Forza4 partita) {
        List<Integer> valide = Colonne.valide(partita);
        return valide.get(caso.nextInt(valide.size()));
    }
}