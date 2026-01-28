import org.junit.jupiter.api.Test;
import study.kireeva.autotesting.Comparison;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ComparisonTest {
    @Test
    void testCompare() {
        assertEquals(1, Comparison.compare(40, 3));
        assertEquals(-1, Comparison.compare(22, 700));
        assertEquals(0, Comparison.compare(1, 1));
    }
}
