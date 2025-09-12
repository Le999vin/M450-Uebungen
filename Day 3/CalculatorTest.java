package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void testAddition() {
        assertEquals(5.0, calc.add(2.0, 3.0), 0.0001);
    }

    @Test
    void testSubtraction() {
        assertEquals(1.0, calc.subtract(3.0, 2.0), 0.0001);
    }

    @Test
    void testMultiplication() {
        assertEquals(6.0, calc.multiply(2.0, 3.0), 0.0001);
    }

    @Test
    void testDivision() {
        assertEquals(2.0, calc.divide(6.0, 3.0), 0.0001);
    }

    @Test
    void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(5.0, 0));
    }
}