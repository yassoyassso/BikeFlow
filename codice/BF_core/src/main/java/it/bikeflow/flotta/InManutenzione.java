package it.bikeflow.flotta;

/** La bicicletta è in riparazione: torna disponibile solo a fine manutenzione. */
class InManutenzione implements StatoBicicletta {

    @Override
    public String getNome() {
        return "in manutenzione";
    }

    @Override
    public void fineManutenzione(Bicicletta bici) {
        bici.cambiaStato(new Disponibile());
    }
}
