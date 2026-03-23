Guess100 Server

Diese Version von Guess100 kennt zwei neue Funktionalitäten: Logout und Stats. Diese müssen serverseitig implementiert werden.

- Logout: Sucht anhand des Tokens den Eintrag für den aktuellen Benutzer aus und setzt das Token in der Datenbank auf NULL.
- Stats: Berechnet die durchschnittliche Anzahl gespielter Spiele pro Spieler. Beispiel: Anna hat 3 Spiele gespielt, Thomas hat 4 Spiele gespielt. Somit wäre das Ergebnis 3.5.

Ihre Aufgabe besteht darin, diese Funktionalitäten im Server zu implementieren. _Um die genauen Anforderungen zu erkennen, müssen Sie den Client anschauen._

Anschliessend können Sie den Client verwenden, um ihre Lösung zu testen.

Es gibt `TODO` in den folgenden Dateien: `Guess100_Server`, `LogoutHandler` und `StatsHandler`.