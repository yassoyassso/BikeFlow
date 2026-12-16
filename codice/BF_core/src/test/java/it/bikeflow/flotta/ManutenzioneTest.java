package it.bikeflow.flotta;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ManutenzioneTest {

    private static final LocalDate OGGI = LocalDate.of(2026, 12, 16);

    private Bicicletta bici;
    private SegnalazioneGuasto guasto;

    @BeforeEach
    void preparaGuasto() {
        bici = new Bicicletta(1, "BF-001");
        guasto = new SegnalazioneGuasto(bici, "Freno rotto");
    }

    @Test
    void avviareLInterventoBloccaLaBici() {
        new Manutenzione(guasto, "Cambio freno", OGGI);
        assertEquals("in manutenzione", bici.getNomeStato());
        assertEquals(StatoSegnalazione.APERTA, guasto.getStato());
    }

    @Test
    void completareLInterventoLiberaLaBiciEChiudeLaSegnalazione() {
        Manutenzione m = new Manutenzione(guasto, "Cambio freno", OGGI);
        m.completaIntervento();
        assertTrue(bici.isDisponibile());
        assertEquals(StatoSegnalazione.CHIUSA, guasto.getStato());
    }

    @Test
    void nonSiCompletaDueVolte() {
        Manutenzione m = new Manutenzione(guasto, "Cambio freno", OGGI);
        m.completaIntervento();
        assertThrows(IllegalStateException.class, m::completaIntervento);
    }

    @Test
    void unaBiciNoleggiataVaPrimaRestituita() {
        bici.avviaNoleggio();
        assertThrows(IllegalStateException.class, () -> new Manutenzione(guasto, "Cambio freno", OGGI));
        assertEquals("noleggiata", bici.getNomeStato());
    }
}
