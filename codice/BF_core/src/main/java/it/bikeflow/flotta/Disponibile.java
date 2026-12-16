package it.bikeflow.flotta;

/** La bicicletta è libera: si può prenotare, noleggiare o mandare in manutenzione. */
class Disponibile implements StatoBicicletta {

    @Override
    public String getNome() {
        return "disponibile";
    }

    @Override
    public void prenota(Bicicletta bici) {
        bici.cambiaStato(new Prenotata());
    }

    @Override
    public void avviaNoleggio(Bicicletta bici) {
        bici.cambiaStato(new Noleggiata());
    }

    @Override
    public void manutenzione(Bicicletta bici) {
        bici.cambiaStato(new InManutenzione());
    }
}
