# Ratatouille – Android Client

Applicazione Android per la gestione delle attività di un ristorante. Il client consente a personale e amministratori di interagire con le funzionalità offerte dal backend REST.

## Tecnologie

- Java
- Android SDK
- Android Studio
- Retrofit
- Gson
- Firebase
- JUnit
- Mockito

## Funzionalità

- Accesso in base al ruolo (amministratore, supervisore, personale di sala e cucina)
- Gestione di elementi e menu
- Gestione delle attività e degli avvisi
- Gestione delle ordinazioni e dei conti
- Statistiche e funzionalità di supporto alla gestione del ristorante

## Architettura

Il client è organizzato in package dedicati a:
- `model/`: modelli dei dati
- `view/`: schermate e interazioni Android
- `presenter/`: logica applicativa, adapter e integrazione REST tramite Retrofit

## Configurazione del backend

L'indirizzo API non è più hardcoded nel codice Java. Il valore viene letto da `BuildConfig.API_BASE_URL`.

Per l'emulatore Android, il progetto usa come default:

```text
http://10.0.2.2:8080/
```

Per usare un server differente, passa la proprietà Gradle durante la build:

```bash
./gradlew assembleDebug -PAPI_BASE_URL=http://INDIRIZZO_SERVER:PORTA/
```

Sostituisci l'indirizzo con quello del backend raggiungibile dal dispositivo o dall'emulatore. Il backend è disponibile nel repository [Ratatouille23-Server](https://github.com/Elideb99/Ratatouille23-Server).

## Test

I test unitari sono nella cartella `app/src/test`. Il progetto include JUnit e Mockito.

## Nota

Progetto universitario a scopo dimostrativo. Per un utilizzo reale, configurare endpoint HTTPS, autenticazione robusta e regole di sicurezza per i servizi Firebase.
