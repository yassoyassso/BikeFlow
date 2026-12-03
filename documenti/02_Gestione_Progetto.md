# gestione progetto
come ci dividiamo il lavoro
definiamo tre ruoli principali
# ACCOSTAMENTO CASI UML CON IL CICLO DI VITA DEL SOFTWARE

È possibile associare le diverse fasi dello sviluppo del software ai diagrammi UML più adatti, essi fungono come strumento di comunicazione e analisi per il team.  
Nelle diverse fasi del ciclo di vita del software vengono usati nelle seguenti maniere:
* analisi dei requisiti: lo scopo dell’UML è quello di capire e specificare i requisiti del sistema agli stakeholder e perciò
  vengono usati diagrammi di casi d’uso,di  attività e di  stato.
* Progettazione: l’UML serve a definire l’architettura e le interazioni, e vengono usati diagrammi di classe, sequenza,
  componenti e distribuzione.
* Implementazione: fungono come guida per gli sviluppatori e vengono usati diagrammi di classi e sequenza.
* Verifica e validazione: l’UML aiuta a progettare i test e verificare la correttezza del sistema e si usano i casi d’uso,
  attività e stato.
* Manutenzione ed evoluzione: lo scopo è quello di documentare e aggiornare il sistema, facilitando le modifiche e
  aggiornamenti, e per far ciò si possono usare tutti i diagrammi precedenti.

**PROJECT MANAGEMENT – ORGANIZZAZIONE DEL GRUPPO**

# BikeFlow – Divisione dei ruoli e delle responsabilità

|  |  |
|---|---|
| Corso | Ingegneria del software, a.a. 2026/2027 |
| Documento | Project Management – sezione «Organizzazione del gruppo» |
| Riferimento | Project Plan v1.2, sezioni 3, 7, 10 e 12.4 |
| Versione | 1.0 (bozza per approvazione) |
| Data | 3 dicembre 2026 |
| Repository | https://github.com/ykhariche-cell/BikeFlow |

## 1. Scopo e principi

Questo documento registra come sono ripartiti tra i tre componenti del gruppo i moduli di sviluppo e i ruoli di gestione previsti dal Project Plan, e come si verifica che la ripartizione sia equilibrata e coerente. Completa le sezioni 3 e 7 del Project Plan.

La ripartizione segue cinque principi:

1. **Tre moduli e tre ruoli, uno per persona.** Ogni componente ha esattamente un modulo di sviluppo e un ruolo di gestione.
2. **Un solo responsabile per ogni cosa.** Ogni pacchetto di lavoro, documento e modulo ha un responsabile identificabile; gli altri contribuiscono.
3. **Modulo e ruolo si rafforzano a vicenda.** L’abbinamento tra modulo e ruolo è scelto perché le competenze richieste dal ruolo servono anche nel modulo (sezione 2).
4. **Carico equilibrato.** Il carico di ciascun componente è di circa 40 ore (sezione 6), con uno scarto massimo di 2 ore.
5. **Controllo incrociato.** Nessuno revisiona il proprio lavoro: le code review e le sostituzioni seguono una rotazione fissa (sezione 7).

## 2. Assegnazione

| Componente | Account GitHub | Modulo | Ruolo di gestione |
|---|---|---|---|
| Sara Ounifi | saraounifi | Componente 1 – Utenti e amministrazione | Responsabile requisiti e modellazione |
| Yassir Khariche | ykhariche-cell | Componente 3 – Prenotazioni e pagamenti | Project manager e architetto |
| Amine Guelmine | Aamine00 | Componente 2 – Biciclette e stazioni | Responsabile design, qualità e test |

**Perché questi abbinamenti**

- **Componente 1 e requisiti e modellazione.** Il modulo Utenti e amministrazione definisce gli attori del sistema (cliente, abbonato, amministratore) e le relative funzioni: sono la materia prima dei requisiti e dei casi d’uso. Chi li specifica conosce meglio di tutti cosa questo modulo deve fare.
- **Componente 3 e project manager e architetto.** Prenotazioni e pagamenti è il modulo che dipende sia dagli utenti sia dalle biciclette, quindi è il punto in cui l’integrazione è più delicata. Chi gestisce architettura, repository e integrazione dei moduli lo sviluppa con la visione d’insieme necessaria. Il project manager è inoltre il titolare del repository GitHub, e quindi gestisce accessi, protezione del branch *main* e release.
- **Componente 2 e design, qualità e test.** Biciclette e stazioni contiene la logica più ricca di stati e transizioni (ciclo di vita della bicicletta, pattern State) e i casi più delicati di concorrenza. Sono gli stessi aspetti che il ruolo modella con i diagrammi comportamentali e verifica con i test.

*Nota.* L’assegnazione dei nomi può essere modificata dal gruppo, a patto di mantenere i principi della sezione 1; ogni modifica va registrata nella sezione 9.

## 3. Moduli di sviluppo

### 3.1 Componente 1 – Utenti e amministrazione (Sara Ounifi)

| Voce | Contenuto |
|---|---|
| Funzioni | Registrazione, accesso e autenticazione, profilo, abbonamenti, funzioni amministrative e amministrazione degli utenti |
| Pacchetti di lavoro | WP4 (It.1), WP8 (It.3–4) |
| Offre agli altri moduli | Identità dell’utente e stato dell’abbonamento, necessari al Componente 3 per verificare chi può prenotare e per applicare le tariffe |
| Usa dagli altri moduli | Dati di noleggio e pagamento del Componente 3 per i report amministrativi |
| Test | Test JUnit di registrazione, accesso, profilo e abbonamenti |

### 3.2 Componente 2 – Biciclette e stazioni (Amine Guelmine)

| Voce | Contenuto |
|---|---|
| Funzioni | Biciclette e stazioni, disponibilità, stato della bicicletta, manutenzione, segnalazione guasti |
| Pacchetti di lavoro | WP5 (It.1 e It.3) |
| Offre agli altri moduli | Disponibilità e stato delle biciclette, notificati al Componente 3 |
| Usa dagli altri moduli | Eventi di noleggio e restituzione del Componente 3, che aggiornano lo stato della bicicletta |
| Pattern | State (stati della bicicletta), in coerenza con la state machine |
| Test | Test JUnit di stato, disponibilità e manutenzione, con il caso di concorrenza sulla stessa bicicletta |

### 3.3 Componente 3 – Prenotazioni e pagamenti (Yassir Khariche)

| Voce | Contenuto |
|---|---|
| Funzioni | Prenotazioni, avvio e conclusione dei noleggi, storico, calcolo dei costi, pagamenti simulati |
| Pacchetti di lavoro | WP6 e WP7 (It.2) |
| Usa dagli altri moduli | Identità e abbonamento dal Componente 1; disponibilità e stato dal Componente 2 |
| Offre agli altri moduli | Eventi di noleggio e restituzione; dati dei pagamenti per i report |
| Pattern | Strategy (calcolo della tariffa), Observer (notifiche) |
| Test | Test JUnit di prenotazione, noleggio, restituzione e calcolo dei costi |

Le interfacce tra i tre moduli sono concordate insieme all’inizio di ogni iterazione e registrate nel diagramma dei package e in quello dei componenti, come richiesto dalla gestione dell’integrazione (Project Plan 5.4).

## 4. Ruoli di gestione

### 4.1 Project manager e architetto (Yassir Khariche) – 34 ore

**Missione:** garantire che il progetto proceda secondo il piano e che i moduli formino un’architettura coerente.

| Area | Responsabilità |
|---|---|
| Pianificazione | Calendario, iterazioni, monitoraggio dell’avanzamento, registro delle ore, retrospettive, aggiornamento dei rischi |
| Configurazione | Repository, branch protetto, milestone e issue, tag di release, convenzioni di commit |
| Architettura | Stile a livelli, pattern, diagrammi component e package, interfacce tra i moduli |
| Integrazione | Strato di accesso al database (DAO), integrazione dei moduli a fine iterazione, consegna finale |
| Manutenzione | Refactoring e documento di Maintenance |

**Documenti:** 1 – Project Plan, 2 – Project Management, 6 – Maintenance; sezione architettura del documento 4. **Pacchetti di lavoro:** WP2, WP3c, WP9, WP12 e la parte di WP11 sui documenti 1, 2 e 6.
**Autorità:** decide il merge delle pull request sul branch *main* dopo la review e dichiara chiusa l’iterazione.

### 4.2 Responsabile requisiti e modellazione (Sara Ounifi) – 34 ore

**Missione:** garantire che il sistema realizzi ciò che serve e che sia descritto con modelli corretti.

| Area | Responsabilità |
|---|---|
| Requisiti | Attori, requisiti funzionali e non funzionali, casi d’uso, priorità, affinamento a ogni iterazione |
| Modellazione di analisi | Use case diagram, class diagram di dominio, activity diagram |
| Progetto StarUML | Cura del file di progetto e coerenza tra i diagrammi |
| Qualità del software | Caratteristiche di qualità richieste nel documento dei requisiti |

**Documenti:** 3 – Requisiti; sezione diagrammi di analisi del documento 4. **Pacchetti di lavoro:** WP1, WP3 e la parte di WP11 sul documento 3.
**Autorità:** valida che ogni funzione implementata corrisponda a un caso d’uso approvato.

### 4.3 Responsabile design, qualità e test (Amine Guelmine) – 33 ore

**Missione:** garantire che il software sia ben progettato nel dettaglio e che funzioni come previsto.

| Area | Responsabilità |
|---|---|
| Design di dettaglio | Progettazione delle classi e applicazione dei pattern a livello di modulo |
| Modellazione comportamentale | State machine, sequence diagram, communication o timing diagram |
| Test | Piano di test, convenzioni JUnit, test di integrazione, misura della copertura |
| Qualità | Metriche e strumenti di controllo, coordinamento delle code review |

**Documenti:** 5 – Testing; sezione progettazione di dettaglio del documento 4. **Pacchetti di lavoro:** WP3b, WP10 e la parte di WP11 sul documento 5.
**Autorità:** può bloccare una pull request che non supera i test o non rispetta le convenzioni.

**Regola sui test.** Ogni componente scrive i test del proprio modulo; il responsabile del ruolo definisce cosa testare e come, scrive i test di integrazione e verifica la copertura. In questo modo i test non diventano compito di una sola persona.

## 5. Chi fa cosa: matrice delle attività

**R** = responsabile (guida e risponde del risultato); **C** = contribuisce.

| Attività | Project manager e architetto | Resp. requisiti e modellazione | Resp. design, qualità e test |
|---|:-:|:-:|:-:|
| Pianificazione e monitoraggio | R | C | C |
| Repository, branch, release | R | C | C |
| Requisiti e casi d’uso | C | R | C |
| UML di analisi (use case, dominio, activity) | C | R | C |
| UML comportamentali (state, sequence, communication/timing) | C | C | R |
| Component e package diagram | R | C | C |
| Architettura e design pattern | R | C | C |
| Design di dettaglio | C | C | R |
| Implementazione del proprio modulo | ciascuno | ciascuno | ciascuno |
| Integrazione dei moduli | R | C | C |
| Piano di test, copertura, metriche | C | C | R |
| Refactoring | R | C | C |
| Documentazione | 1, 2, 6 | 3 | 5 |
| Documento 4 – Design | architettura | analisi | dettaglio e comportamento |
| Presentazione finale | tutti | tutti | tutti |

## 6. Carico di lavoro

| | Yassir (PM e architetto) | Sara (requisiti e modellazione) | Amine (design, qualità e test) |
|---|---:|---:|---:|
| Ore del ruolo | 34 | 34 | 33 |
| Ore di implementazione del modulo | 7 (Comp. 3) | 6 (Comp. 1) | 6 (Comp. 2) |
| **Totale** | **41** | **40** | **39** |

La ripartizione delle ore per attività è nella sezione 12.4 del Project Plan. Il totale è di 120 ore, con uno scarto massimo di 2 ore tra i componenti. Il registro delle ore, aggiornato ogni settimana, permette di verificare lo scarto reale a fine di ogni iterazione.

## 7. Compiti per iterazione

| Iterazione | Sara (Comp. 1 · requisiti) | Yassir (Comp. 3 · PM e architetto) | Amine (Comp. 2 · design, qualità e test) |
|---|---|---|---|
| It.1 (30 nov – 13 dic) | Registrazione, accesso, profili; requisiti v1 | Base comune: livelli, database H2, DAO, repository e milestone | Biciclette, stazioni, disponibilità, pattern State; primi test JUnit |
| It.2 (14 – 27 dic) | Verifica requisiti di noleggio; supporto all’identità utente | Prenotazioni, noleggio, restituzione, tariffa e pagamento | Integrazione dello stato bicicletta con i noleggi; test di integrazione |
| It.3 (7 – 20 gen) | Abbonamenti e avvio delle funzioni amministrative | Integrazione abbonamenti e tariffe; aggiornamento architettura | Guasti e manutenzione; test di concorrenza |
| It.4 (21 gen – 4 feb) | Funzioni amministrative e report; requisiti finali | Refactoring, integrazione finale, consegna | Metriche, copertura e controllo qualità finale |

**Rotazione delle code review.** Le pull request di Yassir sono controllate da Sara, quelle di Sara da Amine, quelle di Amine da Yassir. Nessuno controlla il proprio codice.

**Sostituzioni.** In caso di assenza prolungata, il project manager è sostituito dal responsabile requisiti, il responsabile requisiti dal responsabile design, qualità e test, e quest’ultimo dal project manager. Lo stesso ordine vale per i moduli.

## 8. Decisioni, contributi individuali e presentazione

**Decisioni.** Il gruppo ha uno schema democratico decentralizzato (Project Plan 3.3). Le decisioni tecniche importanti, come le interfacce tra i moduli, la scelta dei pattern e le modifiche al calendario, sono prese insieme in riunione e registrate. Se non si trova un accordo, decide il responsabile del ruolo competente.

**Tracciabilità.** I contributi di ciascuno sono verificabili dal professore tramite le issue assegnate a una persona, le pull request con la relativa review, i commit collegati alle issue e il registro delle ore.

**Presentazione orale (30 minuti).** Ogni componente presenta il proprio modulo e il proprio ruolo, in circa 8 minuti ciascuno, più circa 6 minuti per introduzione e dimostrazione dell’applicazione e dei test. Ognuno deve saper spiegare anche le scelte degli altri, perché le attività di analisi, design e test sono condivise.

## 9. Modifiche alla ripartizione

Le modifiche all’assegnazione di moduli o ruoli sono decise dal gruppo, registrate nella tabella seguente e riportate nella sezione 13 del Project Plan.

| Versione | Data | Modifica |
|---|---|---|
| 1.0 | 03/12/2026 | Prima versione della divisione dei ruoli |
