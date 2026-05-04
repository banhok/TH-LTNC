import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Account type for daily checking transactions. */
public class CheckingAccount extends Account {
  private static final Logger logger = LoggerFactory.getLogger(CheckingAccount.class);

  /** Creates a checking account. */
  public CheckingAccount(long accountNumber, double balance) {
    super(accountNumber, balance);
  }

  @Override
  public void deposit(double amount) {
    double initialBalance = getBalance();
    try {
      doDepositing(amount);
      double finalBalance = getBalance();
      Transaction transaction =
          new Transaction(
              Transaction.TYPE_DEPOSIT_CHECKING, amount, initialBalance, finalBalance);
      addTransaction(transaction);
      logger.info("Deposited {} into checking account {}", amount, getAccountNumber());
    } catch (BankException e) {
      logger.warn("Checking deposit failed for account {}: {}", getAccountNumber(), e.getMessage());
    }
  }

  @Override
  public void withdraw(double amount) {
    double initialBalance = getBalance();
    try {
      doWithdrawing(amount);
      double finalBalance = getBalance();
      Transaction transaction =
          new Transaction(
              Transaction.TYPE_WITHDRAW_CHECKING, amount, initialBalance, finalBalance);
      addTransaction(transaction);
      logger.info("Withdrew {} from checking account {}", amount, getAccountNumber());
    } catch (BankException e) {
      logger.warn(
          "Checking withdraw failed for account {}: {}", getAccountNumber(), e.getMessage());
    }
  }
}
