import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calc = new Calculator();

    @ParameterizedTest(name = "add({0},{1}) = {2}")
    @CsvSource({ "2,3,5", "-1.5,1.5,0", "0,0,0" })
    void add(double a, double b, double expected) {
        assertEquals(expected, calc.add(a,b), 1e-9);
    }

    @ParameterizedTest(name = "subtract({0},{1}) = {2}")
    @CsvSource({ "3,2,1", "-1,-1,0", "0,5,-5" })
    void subtract(double a, double b, double expected) {
        assertEquals(expected, calc.subtract(a,b), 1e-9);
    }

    @ParameterizedTest(name = "multiply({0},{1}) = {2}")
    @CsvSource({ "2,3,6", "0,7,0", "-2,4,-8" })
    void multiply(double a, double b, double expected) {
        assertEquals(expected, calc.multiply(a,b), 1e-9);
    }

    @ParameterizedTest(name = "divide({0},{1}) = {2}")
    @CsvSource({ "6,3,2", "-8,2,-4" })
    void divide(double a, double b, double expected) {
        assertEquals(expected, calc.divide(a,b), 1e-9);
    }

    @Test @DisplayName("Division durch 0 wirft Exception")
    void divide_byZero() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(1,0));
    }
}