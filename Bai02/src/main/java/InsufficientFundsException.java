import java.util.Locale;

/** Exception thrown when an account does not have enough balance. */
public class InsufficientFundsException extends BankException {
  /** Creates an exception for the failed withdrawal amount. */
  public InsufficientFundsException(double amount) {
    super(
        "Insufficient account balance for $"
            + String.format(Locale.US, "%.2f", amount)
            + " transaction");
  }
}
