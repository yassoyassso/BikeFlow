# REQUISITI FUNZIONALI
In questo documento si discutono i requisiti che il sistema deve avere, ovvero vincoli che deve rispettare, Grande sara
### l’utente può:
* registrazione
* prenotare le bici
* noleggiarle
* verificare la disponibilità tramite app
* paga
* contatta l’amministrazione
* il cliente voluto da sara fa l’abbonamento
* salvare una bici o stazione
* scan
  
### l’amministrazione:
* fare modifiche ai costi
* aggiorna stazioni 
* aggiorna biciclette
* manutenzione del sistema
* accesso ai dati del cliente 
* gestisce l’abbonamento
* vedere il totale dei noleggi in un giorno ecc
### l’app:
* verifica disponibilità bici e stazioni
* verifica del parcheggio
* permette di contattare l’assistenza
* da indicazioni per raggiungere la bici
* informazioni base 
### l’assistenza cliente:
* mettersi in contatto col cliente
### operatore:
* si occupa di raccontarle le bici 
* si occupa della manutenzione

# REQUISITI NON FUNZIONALI:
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

