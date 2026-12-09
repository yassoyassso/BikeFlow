Questo documento descrive come testerete BikeFlow per individuare errori e verificare che i requisiti siano rispettati.
1. Introduzione
Spiega:
- A cosa serve il documento.
- Perché il testing è importante per BikeFlow.
- Quali aspetti del sistema verranno verificati.
In pratica: devi presentare lo scopo del documento e anticipare cosa conterrà.
2. Strategia di testing
Descrivi l'approccio che userete per testare il software.

Per esempio:
- Quando verranno effettuati i test.
- Se i test saranno eseguiti durante ogni iterazione.
- Come verranno individuati e gestiti gli errori.
Dato che BikeFlow segue un processo iterativo, ha senso prevedere test durante ogni iterazione, non soltanto alla fine.
3. Tipologie di test
Descrivi le diverse categorie di test che intendete utilizzare.

Potete includere:
- Unit Testing: verifica delle singole classi e dei singoli metodi.
- Integration Testing: verifica che componenti diversi funzionino correttamente insieme.
- System Testing: verifica del funzionamento complessivo di BikeFlow.
- Acceptance Testing: verifica che il sistema soddisfi i requisiti e le esigenze degli utenti.
4. Casi di test
Qui devi descrivere concretamente cosa testerete.

Esempi:
- Registrazione di un nuovo utente.
- Login con credenziali corrette e scorrette.
- Ricerca delle biciclette disponibili.
- Prenotazione di una bicicletta.
- Avvio e conclusione di un noleggio.
- Calcolo del costo del noleggio.
- Gestione delle biciclette da parte dell'amministratore.
Per ogni caso di test potete indicare: input, operazione eseguita e risultato atteso.
5. Strumenti di testing
Indica quali strumenti utilizzerete.

Nel vostro caso:
- JUnit: per i test automatici in Java.
- Maven: per gestire l'esecuzione dei test.
- GitHub: per organizzare il lavoro e monitorare eventuali problemi.
6. Gestione degli errori
Spiega cosa farete quando un test individua un errore:
- Registrazione del problema.
- Assegnazione a un membro del gruppo.
- Correzione del codice.
- Ripetizione dei test per verificare la soluzione.
