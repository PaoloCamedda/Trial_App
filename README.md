# 🏥 Ospedale Management System (Gestionale Ospedaliero)

[![Java](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=java)](https://www.oracle.com/java/)
[![Scene Builder](https://img.shields.io/badge/UI--Design-Scene%20Builder-blue?style=for-the-badge&logo=java)](https://gluonhq.com/products/scene-builder/)
[![JavaFX](https://img.shields.io/badge/Framework-JavaFX-red?style=for-the-badge)](https://openjfx.io/)

Un'applicazione desktop intuitiva e moderna per la gestione dei flussi di lavoro ospedalieri, progettata con un'interfaccia grafica (GUI) nativa in **JavaFX** tramite **Scene Builder** e basata sul linguaggio **Java**.

---

## 📌 Funzionalità Principali

Il sistema si divide in tre macro-aree principali per la gestione della clinica o dell'ospedale:

### 👤 1. Gestione Pazienti
* **Aggiunta Pazienti:** Registrazione di nuovi pazienti nel sistema con dati anagrafici (Nome, Cognome, Codice Fiscale, Data di Nascita, Contatti).
* **Rimozione Pazienti:** Cancellazione sicura di un paziente dal database/archivio in caso di dimissioni o trasferimento.
* **Visualizzazione/Ricerca:** Tabella riassuntiva per consultare rapidamente la lista dei pazienti registrati.

### 🩺 2. Gestione Visite
* **Pianificazione:** Associazione di una nuova visita medica a un paziente specifico.
* **Dettagli Visita:** Inserimento della data, della specializzazione medica (es. Cardiologia, Ortopedia), del medico assegnato e del motivo della visita.

### 💳 3. Gestione Pagamenti e Fatturazione
* **Tracciamento:** Registrazione dei pagamenti dovuti e/o effettuati per ciascuna visita medica.
* **Stato Finanziario:** Monitoraggio dell'importo e dello stato del pagamento (es. *Pagato*, *In attesa*).

---

## 🛠️ Tecnologie Utilizzate

* **Java (JDK 17 o superiore):** Core logic dell'applicazione e programmazione orientata agli oggetti (OOP).
* **JavaFX:** Toolkit grafico per lo sviluppo dell'interfaccia utente.
* **Scene Builder (Gluon):** Tool visuale WYSIWYG per il design dei file FXML (Layout dell'interfaccia).
* **Persistenza Dati:** Gestione dei dati tramite file (es. `.txt` o `.DAT` serializzati) o database relazionale.

---

## 📐 Architettura del Progetto (Pattern MVC)

Il progetto segue rigorosamente il pattern architetturale **Model-View-Controller (MVC)** per garantire la separazione delle responsabilità:



[Image of MVC pattern architecture diagram]


* **Model (Modello):** Contiene le classi che definiscono i dati e la logica di business (es. `Paziente.java`, `Visita.java`, `Pagamento.java`).
* **View (Vista):** I file `.fxml` generati da Scene Builder che definiscono l'aspetto visivo delle schermate.
* **Controller:** Classi Java (es. `MainController.java`) che gestiscono l'interazione dell'utente, catturano i click sui bottoni della View e aggiornano il Model.

---

## 🚀 Come Avviare l'Applicazione

### Prerequisiti
Assicurati di avere installato sul tuo computer:
1. Java JDK 17 o superiore.
2. Un IDE compatibile (IntelliJ IDEA, Eclipse o NetBeans) con il plugin JavaFX configurato, oppure **Maven**.

### Procedura di avvio
1. Clona la repository o scarica i file del progetto.
2. Apri il progetto nel tuo IDE preferito.
3. Se utilizzi **Maven**, puoi compilare ed eseguire il progetto da terminale con:
   ```bash
   mvn clean javafx:run
   ```


   ![Schermata del Gestionale](immagini/app.png)