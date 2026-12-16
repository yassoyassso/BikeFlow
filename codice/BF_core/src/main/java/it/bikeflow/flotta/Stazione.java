package it.bikeflow.flotta;

import java.util.ArrayList;
import java.util.List;

/** Una stazione con un numero massimo di posti per le biciclette. */
public class Stazione {

    private final int idStazione;
    private final String nome;
    private final int capacitaMax;
    private final List<Bicicletta> biciclette = new ArrayList<>();

    public Stazione(int idStazione, String nome, int capacitaMax) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Il nome della stazione è obbligatorio");
        }
        if (capacitaMax <= 0) {
            throw new IllegalArgumentException("La capacità deve essere maggiore di zero");
        }
        this.idStazione = idStazione;
        this.nome = nome;
        this.capacitaMax = capacitaMax;
    }

    public void aggiungi(Bicicletta bici) {
        if (biciclette.contains(bici)) {
            throw new IllegalArgumentException("La bicicletta " + bici.getCodice() + " è già in stazione");
        }
        if (getPostiLiberi() == 0) {
            throw new IllegalStateException("La stazione " + nome + " è piena");
        }
        biciclette.add(bici);
    }

    public void rimuovi(Bicicletta bici) {
        if (!biciclette.remove(bici)) {
            throw new IllegalArgumentException("La bicicletta " + bici.getCodice() + " non è in stazione");
        }
    }

    /** Solo le biciclette che si possono prenotare o noleggiare. */
    public List<Bicicletta> getDisponibili() {
        return biciclette.stream().filter(Bicicletta::isDisponibile).toList();
    }

    /** Conta tutte le biciclette presenti: anche una bici guasta occupa un posto. */
    public int getPostiLiberi() {
        return capacitaMax - biciclette.size();
    }

    public int getIdStazione() {
        return idStazione;
    }

    public String getNome() {
        return nome;
    }

    public int getCapacitaMax() {
        return capacitaMax;
    }
}
