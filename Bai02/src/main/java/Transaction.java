import java.util.Locale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Transaction {
    private static final Logger logger = LoggerFactory.getLogger(Transaction.class);

    public static final int TYPE_DEPOSIT_CHECKING = 1;
    public static final int TYPE_WITHDRAW_CHECKING = 2;
    public static final int TYPE_DEPOSIT_SAVINGS = 3;
    public static final int TYPE_WITHDRAW_SAVINGS = 4;

    private int type;
    private double amount;
    private double initialBalance;
    private double finalBalance;

    public Transaction(int type, double amount, double initialBalance, double finalBalance) {
        this.type = type;
        this.amount = amount;
        this.initialBalance = initialBalance;
        this.finalBalance = finalBalance;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getInitialBalance() {
        return initialBalance;
    }

    public void setInitialBalance(double initialBalance) {
        this.initialBalance = initialBalance;
    }

    public double getFinalBalance() {
        return finalBalance;
    }

    public void setFinalBalance(double finalBalance) {
        this.finalBalance = finalBalance;
    }

    /**
     * Trả về chuỗi mô tả loại giao dịch.
     *
     * @param type Mã loại giao dịch
     * @return Chuỗi mô tả
     */
    public static String getTypeString(int type) {
        switch (type) {
            case TYPE_DEPOSIT_CHECKING:
                return "Nạp tiền vãng lai";
            case TYPE_WITHDRAW_CHECKING:
                return "Rút tiền vãng lai";
            case TYPE_DEPOSIT_SAVINGS:
                return "Nạp tiền tiết kiệm";
            case TYPE_WITHDRAW_SAVINGS:
                return "Rút tiền tiết kiệm";
            default:
                return "Không rõ";
        }
    }

    /**
     * Trả về tóm tắt thông tin giao dịch.
     */
    public String getTransactionSummary() {
        logger.debug("Bắt đầu tạo chuỗi tóm tắt cho giao dịch loại: {}", this.type);

        StringBuilder summary = new StringBuilder();
        summary.append("- Kiểu giao dịch: ").append(getTypeString(type))
                .append(". Số dư ban đầu: $").append(String.format(Locale.US, "%.2f", initialBalance))
                .append(". Số tiền: $").append(String.format(Locale.US, "%.2f", amount))
                .append(". Số dư cuối: $").append(String.format(Locale.US, "%.2f", finalBalance))
                .append(".");

        return summary.toString();
    }
}