import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Base class for all bank accounts. */
public abstract class Account {
  private static final Logger logger = LoggerFactory.getLogger(Account.class);

  public static final String CHECKING_TYPE = "CHECKING";
  public static final String SAVINGS_TYPE = "SAVINGS";

  private long accountNumber;
  private double balance;
  protected List<Transaction> transactionList;

  /** Creates an account with an account number and an opening balance. */
  public Account(long accountNumber, double balance) {
    this.accountNumber = accountNumber;
    this.balance = balance;
    this.transactionList = new ArrayList<>();
  }

  /** Returns the account number. */
  public long getAccountNumber() {
    return accountNumber;
  }

  /** Updates the account number. */
  public void setAccountNumber(long accountNumber) {
    this.accountNumber = accountNumber;
  }

  /** Returns the current balance. */
  public double getBalance() {
    return balance;
  }

  /** Updates the current balance. */
  protected void setBalance(double balance) {
    this.balance = balance;
  }

  /** Returns the transaction list. */
  public List<Transaction> getTransactionList() {
    return transactionList;
  }

  /** Replaces the transaction list, using an empty list when the input is null. */
  public void setTransactionList(List<Transaction> transactionList) {
    if (transactionList == null) {
      this.transactionList = new ArrayList<>();
    } else {
      this.transactionList = transactionList;
    }
  }

  /** Deposits money into this account. */
  public abstract void deposit(double amount);

  /** Withdraws money from this account. */
  public abstract void withdraw(double amount);

  /** Performs common deposit validation and balance update. */
  protected void doDepositing(double amount) throws InvalidFundingAmountException {
    if (amount <= 0) {
      throw new InvalidFundingAmountException(amount);
    }
    balance += amount;
  }

  /** Performs common withdraw validation and balance update. */
  protected void doWithdrawing(double amount) throws BankException {
    if (amount <= 0) {
      throw new InvalidFundingAmountException(amount);
    }
    if (amount > balance) {
      throw new InsufficientFundsException(amount);
    }
    balance -= amount;
  }

  /** Adds a transaction to this account when it is not null. */
  public void addTransaction(Transaction transaction) {
    if (transaction != null) {
      transactionList.add(transaction);
    }
  }

  /** Returns the formatted transaction history of this account. */
  public String getTransactionHistory() {
    StringBuilder history = new StringBuilder();
    history.append("Transaction history for account ").append(accountNumber).append(":\n");

    for (int i = 0; i < transactionList.size(); i++) {
      history.append(transactionList.get(i).getTransactionSummary());
      if (i < transactionList.size() - 1) {
        history.append("\n");
      }
    }

    logger.debug("Loaded transaction history for account {}", accountNumber);
    return history.toString();
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (!(obj instanceof Account)) {
      return false;
    }
    Account other = (Account) obj;
    return accountNumber == other.accountNumber;
  }

  @Override
  public int hashCode() {
    return (int) (accountNumber ^ (accountNumber >>> 32));
  }
}
