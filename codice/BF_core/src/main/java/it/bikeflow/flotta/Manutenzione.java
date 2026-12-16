package it.bikeflow.flotta;

import java.time.LocalDate;

/** Intervento di manutenzione che nasce da una segnalazione di guasto. */
public class Manutenzione {

    private final SegnalazioneGuasto segnalazione;
    private final String intervento;
    private final LocalDate dataInizio;

    /** Avviare l'intervento mette subito la bicicletta in manutenzione. */
    public Manutenzione(SegnalazioneGuasto segnalazione, String intervento, LocalDate dataInizio) {
        if (segnalazione.getStato() == StatoSegnalazione.CHIUSA) {
            throw new IllegalStateException("La segnalazione è già chiusa");
        }
        this.segnalazione = segnalazione;
        this.intervento = intervento;
        this.dataInizio = dataInizio;
        segnalazione.getBicicletta().manutenzione();
    }

    /** La bicicletta torna disponibile e la segnalazione viene chiusa. */
    public void completaIntervento() {
        segnalazione.chiudiSegnalazione();
        segnalazione.getBicicletta().fineManutenzione();
    }

    public String getIntervento() {
        return intervento;
    }

    public LocalDate getDataInizio() {
        return dataInizio;
    }
}
