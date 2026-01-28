import org.testng.annotations.Test;
import study.kireeva.autotesting.Calculator;

import static org.testng.Assert.assertThrows;
import static org.testng.AssertJUnit.assertEquals;

public class CalculatorTest {
    @Test
    public void testFactorial() {
        assertEquals(1, Calculator.factorial(0));
        assertEquals(1, Calculator.factorial(1));
        assertEquals(6, Calculator.factorial(3));
        assertEquals(120, Calculator.factorial(5));
    }

    @Test
    void testFactorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> Calculator.factorial(-1));
    }
}
