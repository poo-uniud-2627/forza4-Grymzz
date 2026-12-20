package forza4;

import java.util.Random;

/** Gioca come un altro computer, ma una volta su cinque sceglie una colonna valida a caso. */
public class Distratto implements Computer {
    private final Computer base;
    private final Computer acaso;
    private final Random caso;

    public Distratto(Computer base, Random caso) {
        this.base = base;
        this.acaso = new ColonnaACaso(caso);
        this.caso = caso;
    }

    @Override
    public int scegli(Forza4 partita) {
        return caso.nextInt(5) == 0 ? acaso.scegli(partita) : base.scegli(partita);
    }
}