## design
Questo documento spiega le scelte progettuali fatte per trasformare i requisiti di BikeFlow in una struttura software concreta.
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
5. **Profilo utente:** permette di accedere al proprio account, registrarsi e modificare i propri dati personali.
Sul lato destro della mappa è inoltre presente un piccolo pannello di controllo contenente:
- Un pulsante per ricentrare la mappa sulla posizione attuale dell'utente.
- Un pulsante per accedere alle impostazioni dell'applicazione.

