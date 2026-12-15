## design
Questo documento spiega le scelte progettuali fatte per trasformare i requisiti di BikeFlow in una struttura software concreta.
Come si presenta BikeFlow e come interagisce il cliente con l'applicazione?
| Sezione |  |
|---|---|
| 1. Introduzione | Scopo e contenuti del documento |
| 2. Architettura software | Come sarà organizzato internamente BikeFlow |
| 3. Progettazione dei componenti | Come sono suddivise le funzionalità nei moduli |
| 4. Progettazione delle classi | Classi, attributi, metodi e relazioni |
| 5. Diagrammi UML | Rappresentazione grafica della progettazione |
| 6. Design pattern | Soluzioni progettuali adottate e motivazioni |
| 7. Progettazione del database | Organizzazione e relazioni tra i dati |
| 8. Interfaccia utente | Struttura delle schermate e interazioni |

## 1. INTRODUZIONE
Questo documento deve spiegare le scelte progettuali fatte per trasformare i requisiti di BikeFlow in una struttura software concreta.
## 2. ARCHITETTURA SOFTWARE
il software è composto da 3 livelli:
1. Presentation Layer: classi che gestiscono l'interfaccia grafica, è l'interfaccia con il qule il cliente intergisce, viene approfondtita nel capitolo 8.
2. Business Logic Layer: classi che elaborano le richieste e applicano le regole del sistema.
3. Data Access Layer: classi che recuperano e salvano i dati nel database.
## 3. PROGETTAZIONE DEI COMPONENTI
## 3. Progettazione dei componenti

Il sistema BikeFlow è suddiviso in cinque componenti principali, ciascuno responsabile di un insieme specifico di funzionalità. Questa suddivisione permette di organizzare il software in moduli distinti, riducendo le dipendenze tra le diverse parti del sistema e facilitandone lo sviluppo e la manutenzione.
I componenti collaborano tra loro per gestire l'intero processo di utilizzo del servizio di bikesharing, dalla registrazione dell'utente fino alla conclusione del noleggio e al pagamento.

### 3.1 Gestione degli utenti
Il componente di gestione degli utenti si occupa delle operazioni relative agli account e ai dati personali degli utenti registrati a BikeFlow. Gestisce la registrazione, l'autenticazione e l'accesso al profilo personale, consentendo inoltre la consultazione e la modifica delle informazioni associate all'account.
Questo componente permette di identificare gli utenti e di verificare i rispettivi ruoli e permessi, assicurando che ciascuno possa accedere esclusivamente alle funzionalità autorizzate.

### 3.2 Gestione di biciclette e stazioni

Il componente di gestione delle biciclette e delle stazioni si occupa di mantenere aggiornate le informazioni relative ai mezzi disponibili e alle stazioni presenti nel sistema.

Gestisce i dati identificativi delle biciclette, la loro posizione, lo stato operativo e la disponibilità. Si occupa inoltre delle informazioni relative alle stazioni, permettendo al sistema di individuare i punti di prelievo e riconsegna delle biciclette.

Questo componente fornisce agli altri moduli le informazioni necessarie per verificare la disponibilità dei mezzi e impedire l'utilizzo di biciclette non disponibili o sottoposte a manutenzione.

### 3.3 Gestione dei noleggi

Il componente di gestione dei noleggi coordina le operazioni necessarie per utilizzare una bicicletta attraverso BikeFlow. Comprende la gestione delle prenotazioni, l'avvio del noleggio e la restituzione del mezzo.

Quando un utente richiede una bicicletta, il componente verifica la disponibilità del mezzo e gestisce la prenotazione. Successivamente, permette di avviare e concludere il noleggio, aggiornando le informazioni relative allo stato della bicicletta e alla durata dell'utilizzo.

Al termine del noleggio, i dati raccolti vengono trasmessi al componente di gestione dei pagamenti per il calcolo del costo del servizio.

### 3.4 Gestione dei pagamenti

Il componente di gestione dei pagamenti si occupa di determinare il costo dei noleggi e di registrare le relative operazioni di pagamento.

Il calcolo dell'importo avviene sulla base delle tariffe definite dal sistema e della durata effettiva del noleggio. Una volta determinato il costo, il componente registra il pagamento e aggiorna le informazioni associate alla transazione.

Nella versione iniziale di BikeFlow, il pagamento viene simulato internamente all'applicazione, senza utilizzare servizi esterni o piattaforme di pagamento reali.

### 3.5 Amministrazione

Il componente di amministrazione comprende le funzionalità riservate agli amministratori del sistema. Permette di gestire e monitorare le informazioni relative agli utenti, alle biciclette e alle stazioni, oltre a consentire la consultazione dei dati relativi ai noleggi e ai pagamenti.

L'amministratore può inoltre intervenire sulla configurazione delle tariffe e consultare report e statistiche sull'utilizzo del servizio.

Questo componente consente di mantenere il controllo generale sul funzionamento di BikeFlow e di monitorare le principali attività svolte dagli utenti.
## 4. PROGETTAZIONE DELLE CLASSI

## 5. DIAGRAMMI UML
ricollegamento uml
## 6. DESIGN PATTERN
## 7. PROGETTAZIONE DEL DATABASE
## 8. INTERFACCIA UTENTE
Il Presentation Layer rappresenta l'interfaccia attraverso cui il cliente interagisce con il software e sarà sviluppato utilizzando Java Swing.
All'avvio, l'applicazione presenta una schermata principale caratterizzata da una mappa geografica che mostra la posizione dell'utente e le biciclette disponibili nelle aree circostanti.
L'interfaccia mette a disposizione cinque icone principali per consentire all'utente di accedere alle diverse funzionalità del sistema:
1. **Home:** permette di tornare alla schermata principale.
2. **Ricerca:** consente di cercare biciclette disponibili in determinate vie o zone della città.
3. **Scanner QR Code:** permette di scansionare il codice QR presente sulla bicicletta per avviare le operazioni di avvio della ride e inoltre anche la possibilità di prenotazione e noleggio.
4. **Assistenza:** consente di contattare il servizio di supporto per ricevere assistenza o segnalare eventuali problemi.
5. **Profilo utente:** permette di accedere al proprio account, registrarsi e modificare i propri dati personali; inoltre da questa schermata si può accedere alle impostazioni.
Sul lato destro della mappa è inoltre presente un piccolo pannello di controllo contenente:
- Un pulsante per ricentrare la mappa sulla posizione attuale dell'utente.

