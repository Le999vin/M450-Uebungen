## Übung 2 – Funktionale Black-Box-Tests für eine Autovermietungs-Webseite

> **Ziel:** Die 5 wichtigsten Ende-zu-Ende Use-Cases ohne Blick in den Code validieren.  
> **Annahmen:** Standard-Checkout, Preise in CHF, 2 Nachkommastellen, Sandbox-Zahlungen.

### Testfall-Tabelle

| **ID** | **Beschreibung** | **Vorbedingungen** | **Testschritte (Black-Box)** | **Erwartetes Resultat** | **Effektives Resultat** | **Status** | **Mögliche Ursache bei Abweichung** |
|---:|---|---|---|---|---|---|---|
| 1 | **Suche & Verfügbarkeit** | Seite erreichbar; Testdaten vorhanden | 1) Startseite öffnen  2) Standort „Zürich HB“ wählen  3) Abholung: heute+7, Rückgabe: heute+10  4) „Suchen“ klicken | Trefferliste < 3 s sichtbar; mind. 1 Fahrzeug verfügbar; Suchzusammenfassung zeigt korrekten Ort/Zeitraum | — | — | Verfügbarkeitsservice down; falsche Zeitzone; Caching/Index fehlerhaft |
| 2 | **Buchung – Standardfahrzeug** | Testnutzer existiert (user@test.ch); gültiges Test-Karten-Token | 1) Aus Testfall 1 Fahrzeug wählen  2) „Zur Kasse“  3) Login  4) Zahlungsdaten eingeben  5) „Zahlungspflichtig buchen“ | Bestätigungsseite mit Buchungsnummer; Bestätigungsmail gesendet; Gesamtpreis = Grundpreis + Gebühren − Rabatte | — | — | Payment-Gateway Fehler; Rundungsfehler; Session-Timeout |
| 3 | **Preisbildung inkl. Extras & Versicherung** | Tarifkatalog aktiv | 1) Fahrzeug wählen  2) Extras: Kindersitz, Navi  3) Versicherung: Vollkasko  4) Checkout bis Preissumme | Zwischensumme zeigt Einzelpreise; Gesamtpreis = Grundpreis + Extras + Versicherung; MwSt/Gebühren korrekt | — | — | Steuerservice/Regeln fehlerhaft; falsche Währung; Promotion kollidiert |
| 4 | **Negativtest – Ungültige Zahlung** | Payment-Sandbox aktiv | 1) Bis Zahlung gehen  2) Karte „4000 0000 0000 0002“ (declined)  3) Absenden | **Keine** Buchung angelegt; klare Meldung „Zahlung abgelehnt“; Formulardaten bleiben erhalten | — | — | Fehlendes Rollback; unklare Fehlerbehandlung; Validierung client/server inkonsistent |
| 5 | **Stornierung & Erstattung** | Buchung aus Testfall 2 vorhanden | 1) „Meine Buchungen“ öffnen  2) Buchung anzeigen  3) „Stornieren“ bestätigen | Status = „Storniert“; Erstattung nach Policy berechnet; Storno-Mail gesendet | — | — | Policy-Engine fehlerhaft; Mail-Worker down; Refund-Job fehlgeschlagen |

### Hinweise
- **Abdeckung:** Happy Path, Preislogik, Zahlungsfehler, Storno.  
- **Metriken (Beispiele):** Suchseite < 3 s, E-Mail ≤ 60 s, Beträge 2 Nachkommastellen.  
- **Datenpflege:** Sandbox-Karten, Testnutzer; Buchungen nach Testlauf aufräumen.

---

## Grafische Übersicht der Kern-Flows (Mermaid)

```mermaid
flowchart LR
  A[Suche] --> B{Verfügbar?}
  B -- Nein --> E[Hinweis/Alternative]
  B -- Ja --> C[Auswahl & Extras]
  C --> D[Checkout & Zahlung]
  D -->|ok| F[Buchungsbestätigung]
  D -->|declined| G[Fehlermeldung Zahlung]
  F --> H[Stornierung/Erstattung]