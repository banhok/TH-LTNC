import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MathUtils {
    private static final Logger logger = LoggerFactory.getLogger(MathUtils.class);

    public static void main(String[] args) {
        MathUtils mathUtils = new MathUtils();
        int result = mathUtils.add(2, 3);
        logger.info("Demo result: {}", result);
    }

    public int add(int a, int b) {
        int result = a + b;
        logger.info("In add() method: a={}, b={}, result={}", a, b, result);
        return result;
    }
}
