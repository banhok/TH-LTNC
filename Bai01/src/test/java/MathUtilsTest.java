import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MathUtilsTest {
    @Test
    public void testAdd1() {
        MathUtils calculator = new MathUtils();
        int actualResult = calculator.add(2, 3);
        int expectedResult = 5;
        assertEquals(expectedResult, actualResult);
    }

}