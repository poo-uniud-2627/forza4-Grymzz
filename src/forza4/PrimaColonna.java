package forza4;

/** Il computer più semplice: la prima colonna valida da sinistra. */
public class PrimaColonna implements Computer {
    @Override
    public int scegli(Forza4 partita) {
        return Colonne.valide(partita).get(0);
    }
}