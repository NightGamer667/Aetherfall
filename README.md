# Aetherfall – The Forgotten Gods

Rekonstruktion des Java-Lernprojekts anhand des im Chat gezeigten Codes. Kein Export des Original-Repositorys.

## Herkunft der Dateien

| Datei | Herkunft |
| --- | --- |
| src/Main.java | Zuletzt gezeigte Main: Logik und Ausgaben beibehalten, Formatierung vereinheitlicht und IntelliJ-TIP-Kommentare entfernt. |
| src/Enemies/Goblin.java | Zuletzt vollständig gezeigte Klasse; Konstruktor auf public geändert, damit Main ihn aufrufen kann. |
| src/player/Player.java | Zuletzt vollständig gezeigte ältere Klasse; setLivepoints() und getPlayerStats() passend zur Main rekonstruiert. Das originale Stats-Format ist unbekannt. |
| src/Parents/Entity.java | Neu rekonstruiert aus super("Goblin", 100, 0, 1), getName() und setLevel(). Weitere einfache Getter/Setter als plausible Ergänzung. |
| src/Story/Intro.java | Klassenaufbau rekonstruiert, Intro aus dem Chat übernommen und um die Namensabfrage ergänzt. |

Die Package-Namen und die eigenständige Player-Klasse wurden bewusst beibehalten. Es wurden keine weiteren Spielsysteme hinzugefügt, damit die eigenen Lernaufgaben erhalten bleiben.

## IntelliJ IDEA

1. ZIP entpacken und den entpackten Projektordner in IntelliJ öffnen (File > Open).
2. Falls nötig JDK 17 als Project SDK auswählen und `src` als Sources Root markieren (Rechtsklick auf src > Mark Directory as > Sources Root).
3. Unter File > Project Structure die Language Level auf 17 einstellen (bzw. SDK default bei JDK 17).
4. `src/Main.java` öffnen und über das grüne Dreieck neben main starten.

Keine zusätzlichen Bibliotheken, Maven oder Gradle erforderlich. Text Blocks erfordern Java 15 oder neuer.

## Terminal

Aus dem Projektordner (mit JDK 17, UTF-8):

```sh
javac --release 17 -encoding UTF-8 -d out src/Main.java src/Enemies/Goblin.java src/Parents/Entity.java src/player/Player.java src/Story/Intro.java
java -cp out Main
```

## Bewusst beibehaltener Entwicklungsstand

- Angreifen verursacht bisher nur Schaden beim Spieler, nicht beim Goblin.
- Verteidigen und Fliehen geben bisher nur Text aus; Fliehen beendet die Schleife noch nicht.
- checkPlayerLevel() wird in Main noch nicht aufgerufen und kann bei Spielerlevel 1 ein Goblinlevel von 0 setzen.
- Lebenspunkte können negativ werden. Nichtnumerische Eingaben werden noch nicht abgefangen.
- Keine Original-Git-Historie, keine IDE-Metadaten und keine weiteren unbekannten Projektdateien enthalten.

Die fünf Java-Dateien wurden mit JDK 21 und der Compileroption --release 17 erfolgreich für Java 17 kompiliert (Classfile-Version 61). Der bisherige Ablauf bis zum Spielertod wurde auf der vorhandenen Java-21-Laufzeit mit Konsoleneingaben geprüft. Eine Java-17-Laufzeit war für den Test nicht installiert. Der Java-Quellcode entspricht unverändert der vorherigen Rekonstruktion.
