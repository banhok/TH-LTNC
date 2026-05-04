/** Base checked exception for bank operation failures. */
public class BankException extends Exception {
  /** Creates a bank exception with a detail message. */
  public BankException(String message) {
    super(message);
  }
}
