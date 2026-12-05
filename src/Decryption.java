/**
 * Die drei Entschluesselungsschritte.
 *
 * Jede Person aus dem Team implementiert genau EINE der drei Methoden.
 *
 * So funktioniert jeder Schritt:
 * - Gehe mit einer geschachtelten for-Schleife ueber jedes Element der Matrix.
 * - Bestimme fuer jedes Element den passenden Buchstaben aus deinem Wort:
 *       char letter = word.charAt(column % word.length());
 *   (Spalte 0 nimmt den 1. Buchstaben, Spalte 1 den 2. usw. - ist das Wort
 *   zu Ende, faengt es wieder von vorne an.)
 * - Verrechne den Wert des Elements mit dem Wert des Buchstabens und schreibe
 *   das Ergebnis zurueck in die Matrix. Tipp: Das Ergebnis einer Rechnung mit
 *   char-Werten ist ein int und muss mit (char) zurueckgewandelt werden.
 */
public class Decryption {

    // ---------------------------------------------------------------------
    // Person 1
    // ---------------------------------------------------------------------

    /**
     * Schritt 1: Addiere zu jedem Element den passenden Buchstaben deines Weihnachts-Entschlüsselungswortes.
     */
    public static void applyDecryptionWord1(char[][] matrix) {
        String word = "Geschenk";

        // TODO Person 1: hier implementieren

    }



    // ---------------------------------------------------------------------
    // Person 2
    // ---------------------------------------------------------------------

    /**
     * Schritt 2: Subtrahiere von jedem Element den passenden Buchstaben deines Weihnachts-Entschlüsselungswortes.
     */
    public static void applyDecryptionWord2(char[][] matrix) {
        String word = "Rentier";

        // TODO Person 2: hier implementieren

    }



    // ---------------------------------------------------------------------
    // Person 3
    // ---------------------------------------------------------------------

    /**
     * Schritt 3: Ersetze jedes Element durch den Rest der Division (Modulo %)
     * durch den passenden Buchstaben deines Weihnachts-Entschlüsselungswortes.
     */
    public static void applyDecryptionWord3(char[][] matrix) {
        String word = "Schnee";

        // TODO Person 3: hier implementieren

    }
}
