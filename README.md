# MajesticProjesticJavastic
Magestico Progestico Di Javastico Fatto Per Riguzzissimo &lt;3

Applicazione desktop per la gestione di una cartoleria (catalogo articoli, magazzino, vendite e clienti), sviluppata in **Java** con interfaccia grafica **JavaFX** progettata tramite **Scene Builder**, build gestita con **Maven** e persistenza dati su **MariaDB**.

## Autori

* **Alessandro Gilli**
* **Chiara Scola**

> Progetto realizzato per i corsi di **Linguaggi di programmazione e laboratorio** e **Basi di dati** (Docenti: *Fabrizio Riguzzi e Giacomo Piva*).

---

## Tecnologie utilizzate

* **Linguaggio:** Java (JDK 17 / 21)
* **Interfaccia grafica:** JavaFX + FXML (progettati con **Scene Builder**)
* **Build & dipendenze:** Apache Maven (`pom.xml`)
* **Database:** MariaDB 

---

## Funzionalità principali

* **Gestione articoli / catalogo:** inserimento, modifica, eliminazione e ricerca di prodotti di cartoleria (es. quaderni, penne, zaini, cancelleria) con prezzo, categoria e scorte.
* **Gestione magazzino:** aggiornamento delle quantità disponibili e controllo delle scorte minime.
* **Gestione vendite / cassa:** registrazione delle vendite, calcolo del totale e scalamento automatico delle quantità a magazzino.
* **Persistenza su database:** salvataggio e lettura strutturata dei dati su **MariaDB**.

## Avvio rapido con Docker
1. avviare il docker container con: docker compose up -d
2. avviare javaFX tramite maven mvn javafx:run

## Configurazione del database (MariaDB)

1. Assicurarsi che il servizio **MariaDB** sia attivo.
2. Creare il database ed eseguire lo script SQL che si trova in `sql/dump.sql`:

   CREATE DATABASE IF NOT EXISTS cartoleria
     CHARACTER SET utf8mb4
     COLLATE utf8mb4_unicode_ci;

   USE cartoleria;

3. Configurare i parametri di connessione al database (URL JDBC, `username` e `password`) nella classe di configurazione o nel file di proprietà del progetto.

---

## Avvio del progetto

### Da IDE 

1. Aprire la cartella del progetto come **progetto Maven**.
2. Attendere il download delle dipendenze da `pom.xml`.
3. Avviare la classe principale `MainApp`.

### Da terminale con Maven

mvn clean javafx:run

*(In alternativa, compilare con `mvn clean package` ed eseguire il JAR generato.)*