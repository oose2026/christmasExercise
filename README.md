# 🎄 Weihnachtsübung: Entschlüssele das Bild

Oh nein! Rudolph, das Rentier, hat versehentlich alle Buchstaben unseres
Weihnachtsbildes durcheinandergewürfelt. Übrig ist nur noch Zeichensalat.
Helft Rudolph, das Bild wieder zu rekonstruieren!

In diesem Projekt arbeitet ihr **zu dritt** an einem gemeinsamen git-Repository.
Im Programm steckt eine verschlüsselte Matrix aus Buchstaben. Jede Person schreibt
**eine** Methode, die die Matrix ein Stück weit entschlüsselt. Erst wenn alle drei
Methoden richtig sind, erscheint das Lösungsbild.

## Das Projekt

| Datei | Inhalt |
|---|---|
| `src/Picture.java` | Hauptprogramm mit der verschlüsselten Matrix. Ruft die drei Methoden nacheinander auf und gibt die Matrix nach jedem Schritt aus. **Hier müsst ihr nichts ändern.** |
| `src/Decryption.java` | Die drei Methoden, die ihr implementiert. |

## Eure Aufgabe

Teilt euch auf: Jede Person übernimmt genau eine Methode in `Decryption.java`.

| Person | Methode | Entschlüsselungswort | Rechenoperation |
|---|---|---|---|
| 1 | `applyDecryptionWord1` | `"Geschenk"` | Addition `+` |
| 2 | `applyDecryptionWord2` | `"Rentier"` | Subtraktion `-` |
| 3 | `applyDecryptionWord3` | `"Schnee"` | Modulo `%` |

So funktioniert jede Methode:

1. Gehe mit einer **geschachtelten for-Schleife** über jedes Element der Matrix
   (äußere Schleife: Zeilen, innere Schleife: Spalten).
2. Bestimme für jedes Element den passenden Buchstaben aus deinem Wort:
   ```java
   char letter = word.charAt(column % word.length());
   ```
   Spalte 0 nimmt den 1. Buchstaben, Spalte 1 den 2. usw. Ist das Wort zu Ende,
   fängt es wieder von vorne an.
3. Verrechne den Wert des Elements mit dem Wert des Buchstabens (mit deiner
   Rechenoperation) und schreibe das Ergebnis zurück in die Matrix.

> **Tipp:** Jeder `char` hat einen Zahlenwert (z. B. `'A'` = 65). Rechnet man mit
> `char`-Werten, ist das Ergebnis ein `int`. Es muss mit `(char)` wieder in einen
> `char` umgewandelt werden.

## Programm starten

- **IntelliJ:** Projekt öffnen, `Picture.java` öffnen und `main` starten.
- **Konsole:**
  ```bash
  javac -d out src/*.java
  java -cp out Picture
  ```

Das Programm gibt die Matrix viermal aus: verschlüsselt, nach Schritt 1, nach
Schritt 2 und nach Schritt 3. Dass die ersten drei Ausgaben wie Zeichensalat
aussehen, ist normal. Erst nach Schritt 3 erscheint das Bild, und nur, wenn
**alle drei** Methoden stimmen.

## Zusammenarbeit mit git

1. Eine Person forkt bzw. kopiert das Repository als neues Repository und lädt die anderen beiden als
   Mitwirkende ein.
2. Alle klonen das neue Repository ihres Teams:
   ```bash
   git clone <URL eures Repositorys>
   ```
3. Jede Person implementiert **nur ihre eigene Methode** und committet:
   ```bash
   git add src/Decryption.java
   git commit -m "Methode applyDecryptionWordX implementiert"
   ```
4. Vor dem Pushen den Stand der anderen holen und dann pushen:
   ```bash
   git pull
   git push
   ```
   Weil ihr an verschiedenen Stellen derselben Datei arbeitet, kann git die
   Änderungen meist automatisch zusammenführen. Kommt es doch zu einem
   Merge-Konflikt, löst ihn gemeinsam: Am Ende müssen alle drei Methoden in der
   Datei stehen.
5. Wenn alle drei gepusht haben: `git pull`, Programm starten und das Bild
   bewundern. 🎁

Frohe Weihnachten! ❄️
