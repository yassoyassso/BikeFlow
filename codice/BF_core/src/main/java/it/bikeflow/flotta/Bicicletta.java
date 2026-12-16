package it.bikeflow.flotta;

import java.util.Objects;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Una bicicletta di BikeFlow. Le operazioni sono delegate allo stato corrente. */
public class Bicicletta {

    private static final Logger LOG = LogManager.getLogger(Bicicletta.class);

    private final int idBicicletta;
    private final String codice;
    private StatoBicicletta stato;

    public Bicicletta(int idBicicletta, String codice) {
        if (codice == null || codice.isBlank()) {
            throw new IllegalArgumentException("Il codice della bicicletta è obbligatorio");
        }
        this.idBicicletta = idBicicletta;
        this.codice = codice;
        this.stato = new Disponibile();
    }

    public void prenota() {
        stato.prenota(this);
    }

    public void annullaPrenotazione() {
        stato.annullaPrenotazione(this);
    }

    public void avviaNoleggio() {
        stato.avviaNoleggio(this);
    }

    public void restituisci() {
        stato.restituisci(this);
    }

    public void manutenzione() {
        stato.manutenzione(this);
    }

    public void fineManutenzione() {
        stato.fineManutenzione(this);
    }

    public boolean isDisponibile() {
        return stato instanceof Disponibile;
    }

    /** Visibile solo nel package: dall'esterno non si può forzare uno stato. */
    void cambiaStato(StatoBicicletta nuovoStato) {
        LOG.info("Bicicletta {}: {} -> {}", codice, stato.getNome(), nuovoStato.getNome());
        this.stato = nuovoStato;
    }

    public int getIdBicicletta() {
        return idBicicletta;
    }

    public String getCodice() {
        return codice;
    }

    public String getNomeStato() {
        return stato.getNome();
    }

    /** Due biciclette sono uguali se hanno lo stesso codice, che è univoco. */
    @Override
    public boolean equals(Object altro) {
        return altro instanceof Bicicletta b && codice.equals(b.codice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codice);
    }

    @Override
    public String toString() {
        return codice + " (" + stato.getNome() + ")";
    }
}
