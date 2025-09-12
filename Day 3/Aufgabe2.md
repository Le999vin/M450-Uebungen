# Aufgabe 2 – JUnit Zusammenfassung

## 1. Grundlegende Annotations

| Annotation | Zweck | Beispiel |
|------------|-------|----------|
| `@Test` | Markiert eine Methode als Testfall | ```java @Test void testAddition() { assertEquals(5, 2+3); }``` |
| `@BeforeEach` | Wird **vor jedem** Test ausgeführt (z. B. Initialisierung) | ```java @BeforeEach void setup() { calc = new Calculator(); }``` |
| `@AfterEach` | Wird **nach jedem** Test ausgeführt (z. B. Cleanup) | ```java @AfterEach void teardown() { db.close(); }``` |
| `@BeforeAll` | Einmal **vor allen** Tests, muss `static` sein | ```java @BeforeAll static void init() { connect(); }``` |
| `@AfterAll` | Einmal **nach allen** Tests, muss `static` sein | ```java @AfterAll static void cleanup() { disconnect(); }``` |
| `@DisplayName` | Lesbarer Testname | ```java @Test @DisplayName("Addition von 2 + 3 = 5") void testAdd() { ... }``` |

---

## 2. Assertions (Überprüfungen)

- `assertEquals(expected, actual)` → Prüft Gleichheit  
- `assertNotEquals(a, b)` → Prüft Ungleichheit  
- `assertTrue(condition)` / `assertFalse(condition)` → Bedingung prüfen  
- `assertThrows(Exception.class, () -> code)` → Erwartete Exception  

**Beispiel:**
```java
@Test
void testDivisionDurchNull() {
    assertThrows(IllegalArgumentException.class, () -> calc.divide(1,0));
}