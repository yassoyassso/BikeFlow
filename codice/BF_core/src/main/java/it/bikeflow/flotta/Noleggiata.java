package it.bikeflow.flotta;

/** La bicicletta è in uso: l'unica cosa possibile è restituirla. */
class Noleggiata implements StatoBicicletta {

    @Override
    public String getNome() {
        return "noleggiata";
    }

    @Override
    public void restituisci(Bicicletta bici) {
        bici.cambiaStato(new Disponibile());
    }
}
