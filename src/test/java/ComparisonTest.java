import org.testng.annotations.Test;
import study.kireeva.autotesting.Comparison;

import static org.testng.AssertJUnit.assertEquals;

public class ComparisonTest {
    @Test
    void testCompare() {
        assertEquals(1, Comparison.compare(40, 3));
        assertEquals(-1, Comparison.compare(22, 700));
        assertEquals(0, Comparison.compare(1, 1));
    }
}
