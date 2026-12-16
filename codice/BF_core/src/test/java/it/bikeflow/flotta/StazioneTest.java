package it.bikeflow.flotta;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StazioneTest {

    private Stazione stazione;
    private Bicicletta bici1;
    private Bicicletta bici2;

    @BeforeEach
    void preparaStazione() {
        stazione = new Stazione(1, "Centrale", 2);
        bici1 = new Bicicletta(1, "BF-001");
        bici2 = new Bicicletta(2, "BF-002");
        stazione.aggiungi(bici1);
    }

    @Test
    void contaIPostiLiberi() {
        assertEquals(1, stazione.getPostiLiberi());
        stazione.rimuovi(bici1);
        assertEquals(2, stazione.getPostiLiberi());
    }

    @Test
    void mostraSoloLeBiciDisponibili() {
        stazione.aggiungi(bici2);
        bici1.prenota();
        assertEquals(List.of(bici2), stazione.getDisponibili());
    }

    @Test
    void unaStazionePienaRifiutaLeBici() {
        stazione.aggiungi(bici2);
        Bicicletta bici3 = new Bicicletta(3, "BF-003");
        assertThrows(IllegalStateException.class, () -> stazione.aggiungi(bici3));
    }

    @Test
    void laStessaBiciNonEntraDueVolte() {
        assertThrows(IllegalArgumentException.class, () -> stazione.aggiungi(bici1));
    }

    @Test
    void nonSiRimuoveUnaBiciAssente() {
        assertThrows(IllegalArgumentException.class, () -> stazione.rimuovi(bici2));
    }

    @Test
    void laCapacitaDeveEsserePositiva() {
        assertThrows(IllegalArgumentException.class, () -> new Stazione(2, "Nord", 0));
    }
}
