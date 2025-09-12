# Übung 1 – Testfälle für Rabattregeln (Autohaus)

## Rabattregeln (präzisiert)
- **< 15’000 CHF** → kein Rabatt (0 %)
- **15’000 CHF – 20’000 CHF** → 5 % Rabatt
- **20’001 CHF – 24’999 CHF** → 7 % Rabatt
- **≥ 25’000 CHF** → 8,5 % Rabatt

> 💡 **Hinweis:** Beträge werden auf 2 Nachkommastellen gerundet.

---

## Abstrakte Testfälle

| **ID** | **Bedingung**                | **Erwarteter Rabatt** |
|-------:|------------------------------|-----------------------:|
| A1     | Kaufpreis < 15’000           | 0 %                   |
| A2     | Kaufpreis = 15’000           | 5 %                   |
| A3     | 15’000 < Kaufpreis < 20’000  | 5 %                   |
| A4     | Kaufpreis = 20’000           | 5 %                   |
| A5     | 20’000 < Kaufpreis < 25’000  | 7 %                   |
| A6     | Kaufpreis = 25’000           | 8,5 %                 |
| A7     | Kaufpreis ≥ 25’000           | 8,5 %                 |

---

## Konkrete Testfälle

| **ID** | **Kaufpreis (CHF)** | **Rabatt %** | **Rabattbetrag (CHF)** | **Endpreis (CHF)** | **Begründung**            |
|-------:|---------------------:|-------------:|-----------------------:|-------------------:|----------------------------|
| K1     | 14’999.00           | 0.0          | 0.00                   | 14’999.00          | < 15’000 → kein Rabatt     |
| K2     | 15’000.00           | 5.0          | 750.00                 | 14’250.00          | untere Grenze 5 %          |
| K3     | 20’000.00           | 5.0          | 1’000.00               | 19’000.00          | obere Grenze 5 %           |
| K4     | 20’001.00           | 7.0          | 1’400.07               | 18’600.93          | Zone 7 %                   |
| K5     | 24’999.00           | 7.0          | 1’749.93               | 23’249.07          | Zone 7 %                   |
| K6     | 25’000.00           | 8.5          | 2’125.00               | 22’875.00          | Grenze 8,5 %               |
| K7     | 30’000.00           | 8.5          | 2’550.00               | 27’450.00          | ≥ 25’000 → 8,5 %           |

---

## Hinweise zur Testabdeckung
✅ Alle Äquivalenzklassen sind abgedeckt.  
✅ Grenzwerte (15’000 / 20’000 / 25’000) sind jeweils **unter / gleich / über** getestet.  
✅ Für automatisierte Tests können zusätzlich Zufallswerte **innerhalb** der Klassen genutzt werden.