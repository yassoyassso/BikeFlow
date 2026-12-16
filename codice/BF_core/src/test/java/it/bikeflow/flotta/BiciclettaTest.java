package it.bikeflow.flotta;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BiciclettaTest {

    private Bicicletta bici;

    @BeforeEach
    void preparaBicicletta() {
        bici = new Bicicletta(1, "BF-001");
    }

    @Test
    void unaBiciNuovaEDisponibile() {
        assertTrue(bici.isDisponibile());
    }

    @Test
    void cicloCompletoPrenotazioneNoleggioRestituzione() {
        bici.prenota();
        assertEquals("prenotata", bici.getNomeStato());
        bici.avviaNoleggio();
        assertEquals("noleggiata", bici.getNomeStato());
        bici.restituisci();
        assertTrue(bici.isDisponibile());
    }

    @Test
    void siPuoNoleggiareSenzaPrenotare() {
        bici.avviaNoleggio();
        assertEquals("noleggiata", bici.getNomeStato());
    }

    @Test
    void annullareLaPrenotazioneLiberaLaBici() {
        bici.prenota();
        bici.annullaPrenotazione();
        assertTrue(bici.isDisponibile());
    }

    @Test
    void nonSiPrenotaDueVolte() {
        bici.prenota();
        assertThrows(IllegalStateException.class, bici::prenota);
        assertEquals("prenotata", bici.getNomeStato());
    }

    @Test
    void nonSiPrenotaUnaBiciNoleggiata() {
        bici.avviaNoleggio();
        assertThrows(IllegalStateException.class, bici::prenota);
    }

    @Test
    void inManutenzioneNonSiPrenotaENonSiNoleggia() {
        bici.manutenzione();
        assertFalse(bici.isDisponibile());
        assertThrows(IllegalStateException.class, bici::prenota);
        assertThrows(IllegalStateException.class, bici::avviaNoleggio);
    }

    @Test
    void nonSiRestituisceUnaBiciNonNoleggiata() {
        assertThrows(IllegalStateException.class, bici::restituisci);
    }

    @Test
    void ilCodiceEObbligatorio() {
        assertThrows(IllegalArgumentException.class, () -> new Bicicletta(2, " "));
    }
}
