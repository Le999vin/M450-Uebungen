## Übung 3 – Teststrategie für einfache Bank-Software

> **Ziel:** Testfälle identifizieren (Black-Box & White-Box) und Verbesserungen vorschlagen.  
> **Annahme:** Kernfunktionen: Konten verwalten, Ein-/Auszahlung, Überweisung, Saldo, Transaktionshistorie; HTTP-Client & JSON (z. B. OkHttp/Gson oder Maven-Abhängigkeiten). Beträge in CHF, 2 Nachkommastellen.

---

### 1) Black-Box-Testfälle (aus Benutzersicht)

| **ID** | **Beschreibung** | **Vorbedingungen** | **Schritte** | **Erwartetes Resultat** | **Effektives Resultat** | **Status** | **Mögliche Ursache bei Abweichung** |
|---:|---|---|---|---|---|---|---|
| BB1 | Konto anlegen | Keine | Formular ausfüllen → Bestätigen | Konto-ID generiert, Startsaldo = 0, Bestätigung angezeigt | — | — | Validierung fehlerhaft, DB-Insert schlägt fehl |
| BB2 | Einzahlen (Happy Path) | Konto existiert | Betrag 100.00 einzahlen | Saldo +100.00; Buchung in Historie | — | — | Rundung/Format, Persistenzfehler |
| BB3 | Abheben (hinreichend Deckung) | Saldo ≥ 50.00 | 50.00 abheben | Saldo −50.00; Buchung protokolliert | — | — | falsche Vergleichslogik „> vs ≥“ |
| BB4 | Abheben (nicht genügend Deckung) | Saldo < 1’000.00 | 1’000.00 abheben | Vorgang abgelehnt, verständliche Fehlermeldung, Saldo unverändert | — | — | fehlende Business-Rule, Race-Condition |
| BB5 | Überweisung intern | Zwei Konten A,B existieren; A-Saldo ≥ X | Von A → B: 75.55 | A −75.55; B +75.55 (2 Dezimalstellen); zwei Buchungen in Historie | — | — | Transaktion nicht atomar, Währung/Skalierung |
| BB6 | Überweisung mit ungültigem Ziel | Konto B existiert nicht | Von A → „B?“: 10.00 | Abbruch mit klarer Meldung, keine Abbuchung | — | — | Fehlerbehandlung unvollständig |
| BB7 | Transaktionshistorie filtern | Konto hat ≥3 Buchungen | Zeitraum/Typ filtern | Gefilterte Liste korrekt, sortiert (neu → alt) | — | — | Filter-/Sortierfehler |
| BB8 | Authentifizierung/Login | Testnutzer vorhanden | Login mit korrekten Daten | Login erfolgreich, Session aktiv | — | — | Session-/Cookie-Problem |
| BB9 | Auth-Fehlerfall | — | Login mit falschem Passwort | Fehlermeldung, keine Session | — | — | Ratenbegrenzung fehlt, Statuscode falsch |
| BB10 | Netz-/Backend-Fehlerrobustheit | Backend simuliert 500/Timeout | Saldo abrufen | Nutzerfreundliche Fehlermeldung; Retry/Abbruch gemäss Policy; keine App-Abstürze | — | — | fehlendes Timeout/Retry, Exception ungefangen |

**Hinweise:**  
- Relevante Randwerte: **0.00**, **sehr kleine Beträge** (0.01), **Grenze** des verfügbaren Saldos, **sehr große Beträge** (z. B. 1’000’000.00), **viele Dezimalen** in Eingaben (müssen korrekt gerundet/validiert werden).  
- Zeitliche Aspekte: Transaktionen in **korrekter Reihenfolge**; **Idempotenz** bei wiederholtem Absenden.

---

### 2) White-Box-Testfälle (Klassen-/Methoden-Ebene, beispielhafte Ziele)

> **Hinweis:** Methodennamen sind Platzhalter – bitte an eure tatsächlichen Klassen/Signaturen anpassen.

| **Modul/Methodenidee** | **Was testen?** | **Rand-/Fehlerfälle** | **Erwartetes Verhalten** |
|---|---|---|---|
| `Account.deposit(amount)` | Positiver Betrag addiert | `amount <= 0`, `null`, Skalierung/2 Dezimalstellen | `IllegalArgumentException`; interne Darstellung in Minor Units (Rappen) |
| `Account.withdraw(amount)` | Deckungsprüfung | `amount == balance`, `amount > balance` | exakt 0 restlich OK; ansonsten Abbruch, keine Nebenwirkungen |
| `Bank.transfer(from,to,amount)` | Atomarität/Transaktion | gleiches Konto, parallel ausgeführt | Alles-oder-nichts; Deadlock-frei; Events/Logs konsistent |
| `Money.add/subtract` (Value Object) | Arithmetik & Rundung | 3+ Dezimalstellen, negative Ergebnisse | Banker’s Rounding oder fest definierte `HALF_UP`; niemals negative Salden ohne Overdraft-Flag |
| `TransactionRepository.save/find` | Persistenz & Ordnung | viele Einträge, Paging/Sorting | stabile Sortierung (Zeitstempel, ID), keine Duplikate |
| `AuthService.login(u,p)` | Hash/Compare/PBKDF | Timing-Angriffe, falsches PW | konstante Zeitvergleiche, Sperrlogik nach N Fehlversuchen |
| `ApiClient.get/post` | HTTP-Fehlerbehandlung | 4xx/5xx, Timeout, JSON-Fehler | sinnvolle Exceptions, Retries wo erlaubt, klare Mapping-Fehler |
| `Serializer.deserialize(json)` | JSON-Mapping | fehlende Felder, zusätzliche Felder | Defaults/Fehler je nach Policy, unbekannte Felder ignorieren/loggen |
| `StatementExporter.toCsv()` | Formatierung | Sonderzeichen, Trennzeichen in Texten | korrekte Quoting/Encoding (UTF-8, `\"`) |

**Abdeckungsempfehlung:**  
- **Branch/Coverage** bei Grenzvergleichen (`<`, `<=`, `>=`).  
- **Konkurrierende** Zugriffe auf Konten (Threading/Locks).  
- **Idempotente** Re-Submits (z. B. Netzwerk-Retry).

---

### 3) Verbesserungen & Best Practices (Empfehlungen)

- **Geldwerte als Value Object** (`Money`): Minor Units (Rappen) + `BigDecimal` mit fester Skalierung; keine `double`-Arithmetik.  
- **Transaktionen/Atomarität:** Überweisungen in DB-Transaktion kapseln; Outbox/Events für Nebenwirkungen.  
- **Validierung & Fehlerbilder:** Einheitliche Fehlerdomäne (z. B. `DomainException`), lokalisierte/klare Meldungen.  
- **Logging/Tracing:** Korrelation-ID pro Request; keine sensiblen Daten loggen.  
- **Security:** Passwort-Hash (Argon2/bcrypt), Rate-Limiting, CSRF-Schutz, sichere Defaults (TLS, HSTS).  
- **Konfiguration:** über `.properties`/ENV, nicht hart kodiert; Secrets via Vault.  
- **Tests:** Given/When/Then, deterministische Testdaten (Factories/Seeder), Mock HTTP (z. B. Testserver), Clock/Time abstrahieren.  
- **CI:** Lint + Unit + Integration + E2E Pipelines; Coverage-Gates; statische Codeanalyse.  

---

### 4) Tabellen zum Ausfüllen (Kurzform für euer Protokoll)

#### Black-Box Protokoll
| ID | Effektives Resultat | Status | Mögliche Ursache |
|---:|---|---|---|
| BB1 |  |  |  |
| BB2 |  |  |  |
| BB3 |  |  |  |
| BB4 |  |  |  |
| BB5 |  |  |  |
| BB6 |  |  |  |
| BB7 |  |  |  |
| BB8 |  |  |  |
| BB9 |  |  |  |
| BB10 |  |  |  |

#### White-Box Protokoll
| Methode | Testname | Effektives Resultat | Status |
|---|---|---|---|
| Account.deposit |  |  |  |
| Account.withdraw |  |  |  |
| Bank.transfer |  |  |  |
| Money.add/subtract |  |  |  |
| TransactionRepository.save/find |  |  |  |
| AuthService.login |  |  |  |
| ApiClient.get/post |  |  |  |
| Serializer.deserialize |  |  |  |
| StatementExporter.toCsv |  |  |  |