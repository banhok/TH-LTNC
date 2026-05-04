import java.util.Locale;

/** Exception thrown when a transaction amount is invalid. */
public class InvalidFundingAmountException extends BankException {
  /** Creates an exception for the invalid transaction amount. */
  public InvalidFundingAmountException(double amount) {
    super("Invalid amount: $" + String.format(Locale.US, "%.2f", amount));
  }
}
