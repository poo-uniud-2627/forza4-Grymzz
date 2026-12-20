// Forza 4 — Programmazione Orientata agli Oggetti e Laboratorio, Udine, a.a. 2026-27
package forza4;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * I vostri test: almeno cinque, scritti da voi PRIMA del codice di Forza4, partendo dal contratto
 * nei commenti di Forza4 (prepara, chiama, controlla).
 *
 * Sopra ogni test, una riga di commento, da sola, che comincia con «// Perché:» e dice quale errore
 * troverebbe nel codice di Forza4. La forma:
 *
 *     // Perché: un codice che … farebbe … invece di …
 *     @Test
 *     void unNomeCheDiceIlCaso() {
 *         Forza4 p = new Forza4();          // prepara
 *         …                                 // chiama
 *         assertEquals(…, …);               // controlla
 *     }
 *
 * Non copiate i test di Forza4Test: scrivete i vostri.
 *
 * Questo file è vostro: i test ufficiali non lo toccano. ConsegnaTest controlla che qui dentro ci
 * siano almeno cinque test, ognuno con il suo «Perché:».
 */
class MieiTest {

    /**
     * Un aiuto, se vi serve: gioca le colonne date, una dopo l'altra (comincia ROSSO), in una
     * partita nuova. Per esempio: Forza4 p = giocaTutte(new int[] {0, 0, 1});
     */
    private static Forza4 giocaTutte(int[] colonne) {
        Forza4 p = new Forza4();
        for (int c : colonne) {
            p.gioca(c);
        }
        return p;
    }

    // Perché: un codice che non dà il primo
    // turno a ROSSO sbaglia la regola 1.
    @Test
    void cominciaRosso() {
        Forza4 p = new Forza4();
        assertEquals(Disco.ROSSO, p.getTurno());
    }


        // Perché: un codice che lascia cambiare la griglia prima di controllare la mossa sporcherebbe la partita.
    @Test
    void colonnaPienaLanciaENonCambiaNulla() {
        Forza4 p = giocaTutte(new int[] {0, 0, 0, 0, 0, 0});
        assertThrows(IllegalArgumentException.class, () -> p.gioca(0));
        assertEquals(Disco.ROSSO, p.getTurno());
        assertFalse(p.isValida(0));
        assertTrue(p.isValida(1));
    }

    // Perché: un codice che non fa cadere il disco sopra agli altri lo metterebbe sempre nella riga 0.
    @Test
    void ilSecondoDiscoSiImpila() {
        Forza4 p = new Forza4();
        assertEquals(0, p.gioca(4));
        assertEquals(1, p.gioca(4));
        assertEquals(Disco.GIALLO, p.get(1, 4));
    }

    // Perché: un codice che non controlla quattroInFila dopo la mossa non farebbe vincere nessuno.
    @Test
    void ilVincitoreFinisceLaPartita() {
        Forza4 p = giocaTutte(new int[] {0, 1, 0, 1, 0, 1, 0});
        assertEquals(Disco.ROSSO, p.getVincitore());
        assertTrue(p.isFinita());
    }

    // Perché: un codice che a partita finita lascia un turno o delle colonne valide permetterebbe di continuare.
    @Test
    void finitaNessunTurnoNessunaColonna() {
        Forza4 p = giocaTutte(new int[] {0, 1, 0, 1, 0, 1, 0});
        assertNull(p.getTurno());
        for (int c = 0; c < 7; c++) {
            assertFalse(p.isValida(c));
        }
        assertThrows(IllegalArgumentException.class, () -> p.gioca(2));
    }
}
