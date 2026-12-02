# REQUISITI 
In questo documento si discutono i requisiti che il sistema deve avere, ovvero vincoli che deve rispettare, Grande sara
I principali attori che interagiscono con il sistema BikeFlow sono:
* Il cliente/l'utente, che utilizza il servizio;
* l'amministratore, che gestisce i dati del cliente e delle bici, in generale gestisce la piattaforma;
* l'assistenza dei clienti che si mette in contatto con il cliente in caso di esigenze;
* l'operatore che interviene fisicamente in caso di guasti idk.
## 3.1 REQUISITI FUNZIONALI
Si elencano le funionalità che il software deve avere in base agli attori elencati sopra.
### 3.1.1 l’utente
* registrazione
* prenotare le bici
* noleggiarle
* verificare la disponibilità tramite app
* paga
* contatta l’assistenza
* scan
  
### 3.1.2 l’amministrazione:
* fare modifiche ai costi
* aggiorna stazioni 
* aggiorna biciclette
* accesso ai dati del cliente 
* accesso al report giornaliero

### togliamo? l’app:
* verifica disponibilità bici e stazioni
* verifica del parcheggio
* permette di contattare l’assistenza
* da indicazioni per raggiungere la bici
* informazioni base

### 3.1.3 l’assistenza cliente:
* mettersi in contatto col cliente
* accesso ai dati del cliente
* accesso ai dati della stazione e bici
  
### 3.1.4 operatore:
* si occupa di raccogliere le bici 
* si occupa della manutenzione delle bici e stazioni
* deve consentire all’operatore di individuare la posizione della bicicletta in caso di malfunzionamento
* deve consentire all’operatore di effettuare le manutenzioni necessarie
* deve permettere all’operatore di ricevere le segnalazioni di manutenzione e/o malfunzionamenti
* deve segnalare all'amministratore lo stato della bici e delle stazioni.

### sistema di pagamento
### sistema di geolocalizzazione



# 3.2 REQUISITI NON FUNZIONALI:
Il capitolo 9 del project plan parla dell’assicurazione della qualità interne esterne, che è parte integrante del processo di sviluppo, ci concentriamo su quelle esterne che devono assicurare un funzionamento adeguato del sistema.  
Tramite gli appunti presi a lezione i requisiti non funzionali che il sistema deve avere secondo la tabella di Mccall sono:
* Correttezza= fa quello che voglio?
* Affidabilità= lo fa sempre accuratamente?
* Efficienza= funzionerà sul mio hardware nel modo migliore possibile?
* Integrità= è sicuro?
* Usabilità = posso eseguirlo?
  
Perciò:
* correttezza: l’applicazione deve eseguire i requisiti specificati ovvero  il sistema deve permettere agli utenti di poter eseguire ogni azione, e agli assistenti di poter comunicare con l’utente in maniera efficiente.
* Affidabilità: il sistema deve funzionare correttamente e gestire gli errori.
* efficienza: le operazioni principali devono essere eseguite senza ritardi inutili perciò ogni azione svolta in prestazioni normali del sistema deve essere svolta in 2 secondi
* Integrità:  l’identità degli utenti può essere protetta tramite un username, le credenziali degli utenti devono essere protette
* Usabilità: l’interfaccia deve essere intuitiva e facile da usare, l’utente deve essere in grado di installare l’app.

Altri requisiti da rispettare sono:
* Manutenibilità: il codice deve essere organizzato, leggibile e facile da modificare.
* Sicurezza: le informazioni degli utenti e le operazioni amministrative devono essere protette da adeguati controlli di accesso (password con hash, permessi per ruolo).

## 3.3 VINCOLI DEL SISTEMA
Il sistema deve essere progettato su ecplise in linguaggio java
i diagrammi devono essere fatti in starUML

ecc
## 3.4 regole 
tipo che il cliente può prenotare solo bici disponibili e non più di una alla volta
## 3.5 CASI D'USO
I principali attori che interagiscono con il sistema BikeFlow sono:
* Il cliente/l'utente, che utilizza il servizio;
* l'amministratore, che gestisce i dati del cliente e delle bici, in generale gestisce la piattaforma;
* l'assistenza dei clienti che si mette in contatto con il cliente in caso di esigenze;
* l'operatore che interviene fisicamente in caso di guasti idk.
  
