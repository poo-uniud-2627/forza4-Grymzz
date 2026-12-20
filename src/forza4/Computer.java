package forza4;

/** Chi sceglie la colonna per il computer (il design pattern strategia). */
public interface Computer {
    /**
     * Pretende: la partita non è finita.
     * Promette: una colonna valida (isValida è vero); la partita non cambia (scegli non chiama gioca).
     */
    int scegli(Forza4 partita);
}
