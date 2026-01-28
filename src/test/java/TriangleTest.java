import org.testng.annotations.Test;
import study.kireeva.autotesting.Triangle;

import static org.testng.Assert.assertThrows;
import static org.testng.AssertJUnit.assertEquals;

public class TriangleTest {
    @Test
    void testValidTriangle() {
        assertEquals(6.0, Triangle.area(3, 4, 5), 0.001);
    }

    @Test
    void testInvalidTriangle() {
        assertThrows(IllegalArgumentException.class, () -> Triangle.area(1, 2, 5));
    }

    @Test
    void testNegativeSide() {
        assertThrows(IllegalArgumentException.class, () -> Triangle.area(-1, 2, 2));
    }
}
