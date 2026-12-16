package it.bikeflow.flotta;

/** La bicicletta è riservata a un utente: può partire il noleggio o annullarsi la prenotazione. */
class Prenotata implements StatoBicicletta {

    @Override
    public String getNome() {
        return "prenotata";
    }

    @Override
    public void annullaPrenotazione(Bicicletta bici) {
        bici.cambiaStato(new Disponibile());
    }

    @Override
    public void avviaNoleggio(Bicicletta bici) {
        bici.cambiaStato(new Noleggiata());
    }
}
