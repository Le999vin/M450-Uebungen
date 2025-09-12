# Aufgabe 1 – Simpler Rechner

## Ziel
- Einführung in **JUnit 5** Unit-Tests anhand einer `Calculator`-Klasse.  
- Alle Grundrechenarten (+, −, ×, ÷) implementieren und testen.  
- Tests mit Entwicklungsumgebung **und** Maven ausführen.

---

## Calculator-Klasse (`/Users/levinpamay/M450-Uebungen/M450-Uebungen/Day 1/Day 3`)

```java
package com.example;

public class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division durch 0 nicht erlaubt");
        }
        return a / b;
    }
}