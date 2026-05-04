public class MathUtils {

    // Hàm cộng
    public int add(int a, int b) {
        return a + b;
    }

    // Hàm chia (có xử lý lỗi chia cho 0)
    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Không thể chia cho 0!");
        }
        return (double) a / b;
    }
}