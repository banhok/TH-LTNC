import java.util.Locale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Represents a successful account transaction. */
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

  /** Creates a transaction with type, amount, opening balance, and closing balance. */
  public Transaction(int type, double amount, double initialBalance, double finalBalance) {
    this.type = type;
    this.amount = amount;
    this.initialBalance = initialBalance;
    this.finalBalance = finalBalance;
  }

  /** Returns the transaction type code. */
  public int getType() {
    return type;
  }

  /** Updates the transaction type code. */
  public void setType(int type) {
    this.type = type;
  }

  /** Returns the transaction amount. */
  public double getAmount() {
    return amount;
  }

  /** Updates the transaction amount. */
  public void setAmount(double amount) {
    this.amount = amount;
  }

  /** Returns the balance before the transaction. */
  public double getInitialBalance() {
    return initialBalance;
  }

  /** Updates the balance before the transaction. */
  public void setInitialBalance(double initialBalance) {
    this.initialBalance = initialBalance;
  }

  /** Returns the balance after the transaction. */
  public double getFinalBalance() {
    return finalBalance;
  }

  /** Updates the balance after the transaction. */
  public void setFinalBalance(double finalBalance) {
    this.finalBalance = finalBalance;
  }

  /** Returns a readable description for a transaction type. */
  public static String getTypeString(int type) {
    switch (type) {
      case TYPE_DEPOSIT_CHECKING:
        return "Checking deposit";
      case TYPE_WITHDRAW_CHECKING:
        return "Checking withdraw";
      case TYPE_DEPOSIT_SAVINGS:
        return "Savings deposit";
      case TYPE_WITHDRAW_SAVINGS:
        return "Savings withdraw";
      default:
        return "Unknown";
    }
  }

  /** Returns a formatted summary of this transaction. */
  public String getTransactionSummary() {
    logger.debug("Creating transaction summary for type {}", type);

    return "- Transaction type: "
        + getTypeString(type)
        + ". Initial balance: $"
        + String.format(Locale.US, "%.2f", initialBalance)
        + ". Amount: $"
        + String.format(Locale.US, "%.2f", amount)
        + ". Final balance: $"
        + String.format(Locale.US, "%.2f", finalBalance)
        + ".";
  }
}
