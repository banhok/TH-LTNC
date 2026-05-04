import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MathUtilsTest {

    MathUtils math = new MathUtils();

    @Test
    public void testAdd() {
        assertEquals(5, math.add(2, 3), "Phép cộng bị sai!");
    }

    @Test
    public void testDivide() {
        assertEquals(5.0, math.divide(10, 2), "Phép chia bị sai!");
    }

    @Test
    public void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            math.divide(5, 0);
        });
    }
}