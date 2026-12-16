package it.bikeflow.flotta;

/**
 * Pattern State: ogni stato della bicicletta è una classe che implementa questa interfaccia.
 *
 * Di base ogni operazione è vietata. Ciascuno stato ridefinisce (@Override)
 * soltanto le operazioni che permette.
 */
interface StatoBicicletta {

    String getNome();

    default void prenota(Bicicletta bici) {
        throw nonPermessa("prenotare");
    }

    default void annullaPrenotazione(Bicicletta bici) {
        throw nonPermessa("annullare la prenotazione di");
    }

    default void avviaNoleggio(Bicicletta bici) {
        throw nonPermessa("noleggiare");
    }

    default void restituisci(Bicicletta bici) {
        throw nonPermessa("restituire");
    }

    default void manutenzione(Bicicletta bici) {
        throw nonPermessa("mandare in manutenzione");
    }

    default void fineManutenzione(Bicicletta bici) {
        throw nonPermessa("terminare la manutenzione di");
    }

    private IllegalStateException nonPermessa(String operazione) {
        return new IllegalStateException(
                "Non si può " + operazione + " una bicicletta nello stato: " + getNome());
    }
}
