# Aufgabe 3 – Banken Simulation

## Überblick
Die Bank-Simulation modelliert ein vereinfachtes Bankensystem.  
Sie besteht aus einer **Bank**, verschiedenen **Kontotypen** (Accounts), **Buchungen** und Hilfsklassen für Formatierung.

---

## Hauptklassen & Aufgaben

### 🔹 Bank
- Methoden: `createAccount()`, `deposit()`, `withdraw()`, `getBalance()`, `print()`.
- Verantwortlich für:
  - Verwaltung der Konten
  - Delegation von Ein-/Auszahlungen an die Accounts
  - Ausgabe aller Informationen (`print()`)

### 🔹 Account (abstrakte Basisklasse)
- Attribute: `id: String`, `balance: long` (Speicherung in Rappen, um Rundungsfehler zu vermeiden).
- Methoden: `deposit()`, `withdraw()`, `canTransact()`, `print()`.
- Hält eine Liste von `Booking` (Buchungen).
- Definiert Standardlogik, die von Unterklassen überschrieben werden kann.

### 🔹 Booking
- Attribute: `amount: long`, `id: String`.
- Stellt eine einzelne Transaktion (Einzahlung oder Auszahlung) dar.
- Methode `print()`: gibt die Buchung lesbar aus.

### 🔹 Kontotypen
- **SavingsAccount**  
  - Erbt von `Account`.
  - Restriktivere Abhebungen.
- **SalaryAccount**  
  - Erbt von `Account`.
  - Erlaubt einfachere Abhebungen, anderes `print()` Verhalten.
- **PromoYouthSavingsAccount**  
  - Erbt von `SavingsAccount`.
  - Hat Promotions-Logik (z. B. Bonus bei Einzahlungen).

### 🔹 BankUtils
- Statische Hilfsklasse mit Formatiermethoden.
- Konstanten: `AMOUNT_FORMAT`, `TWO_DIGIT_FORMAT`.
- Methoden: `formatAmount()`, `formatBankDate()`.

---

## Beziehungen
- `Bank` besitzt **0..n Accounts**.
- Jedes `Account` besitzt **0..n Bookings**.
- Kontotypen (`SavingsAccount`, `SalaryAccount`, `PromoYouthSavingsAccount`) **erben** von `Account`.
- `Bank` und `Account` nutzen `BankUtils` für Ausgabeformatierung.

---

## Typische Abläufe

### Konto anlegen
```java
Bank bank = new Bank();
Account acc = bank.createAccount("K1", new SavingsAccount("K1"));