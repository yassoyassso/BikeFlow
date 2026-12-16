package it.bikeflow.flotta;

import java.util.Objects;

/** Segnalazione di un problema su una bicicletta. */
public class SegnalazioneGuasto {

    private final Bicicletta bicicletta;
    private final String descrizione;
    private StatoSegnalazione stato = StatoSegnalazione.APERTA;

    public SegnalazioneGuasto(Bicicletta bicicletta, String descrizione) {
        this.bicicletta = Objects.requireNonNull(bicicletta, "La bicicletta è obbligatoria");
        if (descrizione == null || descrizione.isBlank()) {
            throw new IllegalArgumentException("La descrizione del guasto è obbligatoria");
        }
        this.descrizione = descrizione;
    }

    public void chiudiSegnalazione() {
        if (stato == StatoSegnalazione.CHIUSA) {
            throw new IllegalStateException("La segnalazione è già chiusa");
        }
        stato = StatoSegnalazione.CHIUSA;
    }

    public Bicicletta getBicicletta() {
        return bicicletta;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public StatoSegnalazione getStato() {
        return stato;
    }
}
