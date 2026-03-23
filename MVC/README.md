# Verschlüsseln mit CrazyCode

CrazyCode ist eine kleine App, die Nachrichten verschlüsselt. Die App sollte so aussehen, wie in der Datei Screenshot.png angezeigt. Nach Eingabe des Keys und der Nachricht klickt man auf "Go", um die Nachricht zu verschlüsseln.

Beim CrazyCode-Verfahren werden nur die Buchstaben A-Z und a-z verschlüsselt. Satzzeichen, Ziffer, internationale Zeichen (z.B. ä é ñ) und alle anderen Zeichen bleiben unverändert.

Um eine Nachricht zu verschlüsseln gibt der Anwender einen Schlüssel („key“) ein. Der Schlüssel besteht lediglich aus den Grossbuchstaben A-Z. Die Verschlüsselung läuft wie folgt ab:

Die Zeichen im Schlüssel werden in Integers umgewandelt, indem man von jedem Zeichen ‚A‘ subtrahiert. Somit wird ‚A‘ zu 0, ‚B‘ zu 1, ‚C‘ zu 2, usw. Beispiel: Wenn der Schlüssel „HALLO“ lautet, ist der bearbeitete Schlüssel [7, 0, 11, 11, 14]

Man legt den bearbeiteten Schlüssel neben die Nachricht. Der Schlüssel wird nach Bedarf wiederholt. Beispiel: Die Nachricht lautet „My secret message!“ Mit dem oben genannten Schlüssel haben wir die folgende Situation:

|   |   |    |    |    |   |   |   |   |   |   |   |   |   |   |   |   |   |
|---|---|----|----|----|---|---|---|---|---|---|---|---|---|---|---|---|---|
| M | y |    | s  | e  | c | r | e | t |   | m | e | s | s | a | g | e | ! |
| 7 | 0 | 11 | 11 | 14 | 7 | 0 | 11 | 11 | 14 | 7 | 0 | 11 | 11 | 14 | 7 | 0 | 11 |

Nun werden die Werte in jeder Spalte addiert, um die Buchstaben im Alphabet zu verschieben. Wenn wir die ersten 4 Spalten betrachten:

- Buchstabe ‚M‘ wird 7 Stellen verschoben, somit entsteht der verschlüsselte Buchstabe ‚T‘.
- Buchstabe ‚y‘ wird um 0 Positionen verschoben, bleibt somit unverändert.
- Das Leerzeichen ist kein Buchstabe und bleibt ebenfalls unverändert.
- Buchstabe ‚s‘ wird um 11 Positionen verschoben. Das wäre vier Positionen nach Ende des Alphabets, also wird wieder bei ‚a‘ angefangen: ‚s‘ wird zu ‚d‘

Hier das Gesamtresultat:

|   |   |   |   |   |   |   |   |   |   |   |   |    |   |   |   |   |   |
|---|---|---|---|---|---|---|---|---|---|---|---|----|---|---|---|---|---|
| M | y |   | s | e | c | r | e | t |   | m | e | s  | s | a | g | e | ! |
| T | y |   | d | s | j | r | p | e |   | t | e | d | d | o | n | e | ! |

Im Model des MVC-Programms gibt es zwei wichtige Methoden. Die Methode `createNumericKey` transformiert den Key als String in ein Array von Zahlen (z.B. „HALLO“ → [7, 0, 11, 11, 14]). Die Methode `CrazyEncode` verwendet die erste Methode und verschlüsselt ("kodiert") Hilfe des resultierenden Arrays die Nachricht. Achten Sie darauf, dass sowohl Gross- wie auch Kleinbuchstaben korrekt verschlüsselt werden.

Es gibt `TODO` im Model, View und Controller!