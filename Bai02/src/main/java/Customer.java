import java.util.ArrayList;
import java.util.List;

/** Represents a bank customer. */
public class Customer {
  private long idNumber;
  private String fullName;
  private List<Account> accountList;

  /** Creates an empty customer. */
  public Customer() {
    this(0L, "");
  }

  /** Creates a customer with an ID number and full name. */
  public Customer(long idNumber, String fullName) {
    this.idNumber = idNumber;
    this.fullName = fullName;
    this.accountList = new ArrayList<>();
  }

  /** Returns the customer ID number. */
  public long getIdNumber() {
    return idNumber;
  }

  /** Updates the customer ID number. */
  public void setIdNumber(long idNumber) {
    this.idNumber = idNumber;
  }

  /** Returns the customer full name. */
  public String getFullName() {
    return fullName;
  }

  /** Updates the customer full name. */
  public void setFullName(String fullName) {
    this.fullName = fullName;
  }

  /** Returns the accounts owned by this customer. */
  public List<Account> getAccountList() {
    return accountList;
  }

  /** Replaces the account list, using an empty list when the input is null. */
  public void setAccountList(List<Account> accountList) {
    if (accountList == null) {
      this.accountList = new ArrayList<>();
    } else {
      this.accountList = accountList;
    }
  }

  /** Adds an account when it is not null and not already present. */
  public void addAccount(Account account) {
    if (account == null) {
      return;
    }
    if (!accountList.contains(account)) {
      accountList.add(account);
    }
  }

  /** Removes an account when it is present. */
  public void removeAccount(Account account) {
    if (account == null) {
      return;
    }
    accountList.remove(account);
  }

  /** Returns a formatted customer information line. */
  public String getCustomerInfo() {
    return "ID Number: " + idNumber + ". Full name: " + fullName + ".";
  }
}
