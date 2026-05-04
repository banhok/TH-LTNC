import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MathUtilsTest {
    @Test
    public void testAddPositiveNumbers() {
        MathUtils mathUtils = new MathUtils();

        assertEquals(5, mathUtils.add(2, 3));
    }

    @Test
    public void testAddNegativeNumbers() {
        MathUtils mathUtils = new MathUtils();

        assertEquals(-5, mathUtils.add(-2, -3));
    }
}
