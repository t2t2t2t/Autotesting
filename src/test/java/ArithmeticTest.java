import org.junit.jupiter.api.Test;
import study.kireeva.autotesting.Arithmetic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArithmeticTest {
    @Test
    void testAdd() {
        assertEquals(3, Arithmetic.add(1, 2));
        assertEquals(-13, Arithmetic.add(-5, -8));
        assertEquals(0, Arithmetic.add(0, 0));
    }
    @Test
    void testSubtract() {
        assertEquals(-1, Arithmetic.subtract(1, 2));
        assertEquals(0, Arithmetic.subtract(0, 0));
        assertEquals(400, Arithmetic.subtract(500, 100));
    }

    @Test
    void testMultiply() {
        assertEquals(2, Arithmetic.multiply(1, 2));
        assertEquals(0, Arithmetic.multiply(0, 0));
        assertEquals(500, Arithmetic.multiply(5, 100));
    }

    @Test
    void testDivide() {
        assertEquals(0.5, Arithmetic.divide(1, 2), 0.001);
        assertEquals(5, Arithmetic.divide(10, 2), 0.001);
        assertEquals(1, Arithmetic.divide(1, 1), 0.001);
    }

    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> Arithmetic.divide(1, 0));
    }
}
