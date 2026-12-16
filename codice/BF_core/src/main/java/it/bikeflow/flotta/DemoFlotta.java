package it.bikeflow.flotta;

import java.time.LocalDate;

/** Piccola dimostrazione del modulo: Run As > Java Application. */
public class DemoFlotta {

    public static void main(String[] args) {
        Stazione stazione = new Stazione(1, "Stazione Centrale", 5);
        Bicicletta bici1 = new Bicicletta(1, "BF-001");
        Bicicletta bici2 = new Bicicletta(2, "BF-002");
        stazione.aggiungi(bici1);
        stazione.aggiungi(bici2);
        System.out.println("Disponibili: " + stazione.getDisponibili());

        bici1.prenota();
        System.out.println("Dopo la prenotazione: " + stazione.getDisponibili());

        try {
            bici1.prenota();
        } catch (IllegalStateException e) {
            System.out.println("Errore previsto: " + e.getMessage());
        }

        SegnalazioneGuasto guasto = new SegnalazioneGuasto(bici2, "Freno rotto");
        Manutenzione intervento = new Manutenzione(guasto, "Sostituzione freno", LocalDate.now());
        System.out.println("Durante la manutenzione: " + stazione.getDisponibili());

        intervento.completaIntervento();
        System.out.println("Dopo la riparazione: " + stazione.getDisponibili());
    }
}
