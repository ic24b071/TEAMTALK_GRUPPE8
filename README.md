# TeamTalk

## Projektbeschreibung

TeamTalk ist eine Chat-Anwendung, die im Rahmen des
ODE-Semesterprojekts entwickelt wird.

Benutzer sollen sich registrieren, anmelden und über
private Chats sowie Gruppenchats miteinander kommunizieren können.

Weitere Funktionen sind die Kontakt- und Nachrichtensuche,
das Speichern von Chatverläufen, Profilbilder, persönliche
Statusmeldungen sowie das Markieren, Bearbeiten und
Weiterleiten von Nachrichten.

Die grafische Benutzeroberfläche wird mit JavaFX und FXML
umgesetzt. Die Kommunikation zwischen Client und Server
erfolgt über TCP. Chatverläufe sollen serverseitig in
Dateien gespeichert werden.

## Projektteam – Gruppe 8

- Eugen Nikshiqi
- Guener Oemer
- Sayed Ahmed


## Aktueller Projektstand

- [x] GitHub-Repository eingerichtet
- [x] JavaFX-Projekt mit Gradle erstellt
- [x] Grundstruktur des Projekts erstellt
- [x] Gemeinsame Klasse ChatMessage implementiert
- [x] Einfache Chatoberfläche mit FXML erstellt
- [x] Lokale Anzeige von Nachrichten implementiert
- [x] Überprüfung auf leere Eingabefelder

Aktuell können Nachrichten lokal eingegeben und angezeigt
werden. Die Netzwerkkommunikation wird im nächsten Schritt
implementiert.

## Aufgabenverteilung

Das Projekt ist in vier Projektphasen unterteilt.
Jedes Teammitglied übernimmt pro Projektphase ein Feature.

### Projektphase 1 (PP1)

| Teammitglied | Feature | Beschreibung |
|---|---|---|
| Eugen Nikshiqi | Registrierung und Login | Ein Konto mit Benutzernamen und Passwort anlegen und sich erneut anmelden. |
| Guener Oemer | Privatchat mit Online-Liste | Einen Online-Kontakt auswählen und private Nachrichten austauschen. |
| Sayed Ahmed | Chatverlauf | Nachrichten in Dateien auf dem Server speichern und nach dem nächsten Login wieder anzeigen. |

### Projektphase 2 (PP2)

| Teammitglied | Feature | Beschreibung |
|---|---|---|
| Eugen Nikshiqi | Kontaktsuche | Die Kontaktliste nach einem Namen oder einem Teil des Namens filtern. |
| Guener Oemer | Nachrichtensuche | Im geöffneten Chat nach einem Begriff suchen und passende Nachrichten anzeigen. |
| Sayed Ahmed | Profilbild | Ein Profilbild festlegen oder ändern. Andere Benutzer sehen es neben dem Namen. |

### Projektphase 3 (PP3)

| Teammitglied | Feature | Beschreibung |
|---|---|---|
| Eugen Nikshiqi | Gruppenchat | Eine Gruppe erstellen und Nachrichten an alle Gruppenmitglieder senden. |
| Guener Oemer | Gruppenname | Eine Gruppe umbenennen. Alle Mitglieder sehen den neuen Namen und den bisherigen Chatverlauf. |
| Sayed Ahmed | Merkliste | Nachrichten markieren und in einer persönlichen Merkliste wiederfinden. |

### Projektphase 4 (PP4)

| Teammitglied | Feature | Beschreibung |
|---|---|---|
| Eugen Nikshiqi | Persönlicher Status | Zwischen „Verfügbar“, „Beschäftigt“ und „Abwesend“ auswählen. Andere Benutzer sehen den Status neben dem Namen. |
| Guener Oemer | Weiterleiten | Eine Nachricht in einen anderen Chat kopieren und als „weitergeleitet“ kennzeichnen. |
| Sayed Ahmed | Nachrichten bearbeiten | Eigene Nachrichten korrigieren. Die Änderung ist für die Beteiligten sofort und nach dem nächsten Login sichtbar. |

## Projektstruktur

| Datei | Beschreibung |
|---|---|
| Launcher.java | Startpunkt der Anwendung |
| TeamTalkApp.java | Startet die JavaFX-Anwendung |
| TeamTalkController.java | Verarbeitung der Benutzereingaben |
| ChatMessage.java | Speicherung von Absender, Empfänger und Nachricht in einem Objekt |
| teamtalk-view.fxml | Aufbau der grafischen Benutzeroberfläche |
