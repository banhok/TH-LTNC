import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Account type for savings transactions. */
public class SavingsAccount extends Account {
  private static final Logger logger = LoggerFactory.getLogger(SavingsAccount.class);

  private static final double MAX_WITHDRAW_LIMIT = 1000.0;
  private static final double MIN_BALANCE_LIMIT = 5000.0;

  /** Creates a savings account. */
  public SavingsAccount(long accountNumber, double balance) {
    super(accountNumber, balance);
  }

  @Override
  public void deposit(double amount) {
    logger.debug("Start savings deposit");
    double initialBalance = getBalance();
    try {
      doDepositing(amount);
      double finalBalance = getBalance();
      Transaction transaction =
          new Transaction(Transaction.TYPE_DEPOSIT_SAVINGS, amount, initialBalance, finalBalance);
      addTransaction(transaction);
      logger.info("Deposited {} into savings account {}", amount, getAccountNumber());
    } catch (BankException e) {
      logger.warn("Savings deposit failed for account {}: {}", getAccountNumber(), e.getMessage());
    }
  }

  @Override
  public void withdraw(double amount) {
    double initialBalance = getBalance();
    try {
      validateSavingsWithdrawal(amount, initialBalance);
      doWithdrawing(amount);
      double finalBalance = getBalance();

      Transaction transaction =
          new Transaction(Transaction.TYPE_WITHDRAW_SAVINGS, amount, initialBalance, finalBalance);
      addTransaction(transaction);

      logger.info(
          "Withdrew {} from savings account {}, balance is {}",
          amount,
          getAccountNumber(),
          finalBalance);
    } catch (BankException e) {
      logger.warn("Savings withdraw failed for account {}: {}", getAccountNumber(), e.getMessage());
    }
  }

  private void validateSavingsWithdrawal(double amount, double initialBalance)
      throws BankException {
    if (amount > MAX_WITHDRAW_LIMIT) {
      throw new InvalidFundingAmountException(amount);
    }
    if (initialBalance - amount < MIN_BALANCE_LIMIT) {
      throw new InsufficientFundsException(amount);
    }
  }
}
