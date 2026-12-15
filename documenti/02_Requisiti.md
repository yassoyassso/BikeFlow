# REQUISITI 
In questo documento discutiamo i requisiti che il sistema deve avere ovvero i vincoli che deve rispettare. 
I principali attori che interagiscono con il sistema BikeFlow sono:
* Il cliente/l'utente, che utilizza il servizio
* L'amministratore, che gestisce i dati del cliente e delle bici, in generale gestisce la piattaforma
* L'assistenza dei clienti che si mette in contatto con il cliente in caso di esigenze
* L'operatore che interviene fisicamente in caso di guasti
## 2.1 REQUISITI FUNZIONALI
Si elencano le funzionalità di ogni attore che il software deve includere.
### 2.1.1 UTENTE:
* Registrazione
* Prenotazione delle bici
* Noleggio
* Verifica la disponibilità attraverso l'app
* Paga
* Contatta l’assistenza
* Scannerizza
* Segnalazione di bug
  
### 2.1.2 AMMINISTRAZIONE:
* Effettua modifiche ai costi
* Accede ai dati delle stazioni e biciclette
* Modifica i dai delle bici
* Accede ai dati del cliente 
* Accede al report giornaliero
* Riceve le segnaletiche da parte degli operatori e dall'assistenza

### APP: // chat dice che dobbiamo rimuoverlo perchè è il sistema stesso
* Verifica disponibilità bici e stazioni
* Verifica del parcheggio
* Permette di contattare l’assistenza
* Fornisce indicazioni per raggiungere la bici
* Informazioni base

### 2.1.3 ASSISTENZA CLIENTE: // da inserire neòl PJP
* Mettersi in contatto col cliente
* Accesso ai dati del cliente
* Accesso ai dati della stazione e bici
* Segnala problematiche del sistema all'amministratore
* Riceve le segnalazioni di bug
  
### 2.1.4 OPERATORE: ** DA INSERIRE NEL PJP**
* Si occupa di raccogliere le bici 
* Si occupa della manutenzione delle bici e stazioni
* Deve consentire all’operatore di individuare la posizione della bicicletta in caso di malfunzionamento
* Deve consentire all’operatore di effettuare le manutenzioni necessarie
* Deve permettere all’operatore di ricevere le segnalazioni di manutenzione e/o malfunzionamenti
* Deve segnalare all'amministratore lo stato della bici e delle stazioni

### Sistema di pagamento
* Offre il servizio di pagamento 
### Sistema di geolocalizzazione ** NEL PJP ABBIAMO DETTO CHE NON VERRA' MESSO ** 
* Fornisce il gps per le biciclette



# 2.2 REQUISITI NON FUNZIONALI:
Il capitolo parla dell’assicurazione delle qualità interne e esterne, che è parte integrante del processo di sviluppo, ci concentriamo su quelle esterne che devono assicurare un funzionamento adeguato del sistema.  
Secondo la tabella di Mccall i requisiti non funzionali che il sistema deve avere sono:
* **Correttezza**= l'applicazione deve eseguire i requisiti specificati ovvero il sistema deve permettere all'utente di poter eseguire ogni azione e agli assistenti di poter comunicare con l'utente in maniera efficiente.
* **Affidabilità**= il sistema deve funzionare correttamente e gestire gli errori.
* **Efficienza** = le operazioni principali devono essere eseguite senza ritardi inutili perciò ogni azione svolta in prestazioni normali del sistema deve essere svolta in 2 secondi, Per esempio: la ricerca delle biciclette disponibili deve restituire i risultati entro 2 secondi in condizioni normali di utilizzo.
* **Integrità**= l’identità degli utenti può essere protetta tramite un username, le credenziali degli utenti devono essere protette.
* **Usabilità** = l’interfaccia deve essere intuitiva e facile da usare, l’utente deve essere in grado di installare l’app.
  
Altri requisiti da rispettare sono:
* **Manutenibilità**: il codice deve essere organizzato, leggibile e facile da modificare.
* **Sicurezza**: le informazioni degli utenti e le operazioni amministrative devono essere protette da adeguati controlli di accesso (password con hash, permessi per ruolo).

## 2.3 VINCOLI DEL SISTEMA:
* Il sistema deve essere progettato su ecplise in linguaggio Java
* I diagrammi devono essere fatti in starUML;
* Linguaggio di programmazione: il sistema deve essere sviluppato utilizzando Java.
* Database: il sistema deve utilizzare un database relazionale per memorizzare utenti, biciclette, prenotazioni e noleggi.
* Autenticazione: l'accesso alle funzionalità riservate deve essere consentito solo agli utenti autenticati.
* Ruoli: il sistema deve distinguere tra utenti e amministratori, assegnando a ciascuno permessi differenti.
* Identificazione biciclette: ogni bicicletta deve essere identificata da un codice univoco.
* Disponibilità: una bicicletta può essere prenotata o noleggiata soltanto se risulta disponibile.
* Prenotazioni: non è consentito prenotare una bicicletta già prenotata o noleggiata.
* Manutenzione: le biciclette segnalate come danneggiate o in manutenzione non possono essere noleggiate.
* Sicurezza: le password degli utenti devono essere memorizzate in forma protetta.
* Gestione amministrativa: le operazioni di amministrazione devono essere accessibili esclusivamente agli utenti con ruolo amministratore.
| Elemento | Categoria corretta |
|---|---|
| Utilizzo di Java | Vincolo tecnologico |
| Utilizzo di Eclipse | Vincolo tecnologico |
| Utilizzo di StarUML | Vincolo relativo alla modellazione |
| Database relazionale | Vincolo tecnologico |
| Autenticazione obbligatoria | Requisito funzionale / di sicurezza |
| Ruoli e permessi | Requisito funzionale / di sicurezza |
| Codice univoco della bicicletta | Regola di business |
| Bicicletta disponibile per il noleggio | Regola di business |
| Password protette | Requisito di sicurezza |
## 2.4 REGOLE: 
* Il cliente può prenotare solo le bici disponibili e non più di una alla volta.
* L'account del cliente deve essere verificato tramite email o sms.
* L'utente deve per forza registrarsi.
* L' utente può segnalare qualsiasi tipo di problematica all' assistenza.
* L' utente deve essere attivo (3 mesi) altrimenti l'account viene disattivato.
* La bici in manutenzione non risulta disponibile.

## 2.4 REGOLE 
* il cliente può prenotare solo bici disponibili e non più di una alla volta
* l'account del cliente deve essere verificato tramite email o sms
* l'utente deve per forza registrarsi
* l' utente può segnalare qualsiasi tipo di problematica all' assistenza
* l' utente deve essere attivo (3 mesi) altrimenti disattivazione account
* una bici in manutenzione non risulta disponibile
## 2.5 CASI D'USO
I principali attori che interagiscono con il sistema BikeFlow sono:
* Il cliente/l'utente, che utilizza il servizio;
* L'amministratore, che gestisce i dati del cliente e delle bici, in generale gestisce la piattaforma;
* L'assistenza dei clienti che si mette in contatto con il cliente in caso di esigenze;
* L'operatore che interviene fisicamente in caso di guasti.
  
