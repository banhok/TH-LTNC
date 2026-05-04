/** Demonstrates the bank system. */
public final class Main {
  private Main() {}

  /** Runs a small bank system demo. */
  public static void main(String[] args) {
    Bank bank = new Bank();
    Customer customer = new Customer(123456789L, "Nguyen Van A");
    bank.getCustomerList().add(customer);

    CheckingAccount account = new CheckingAccount(1001, 5000.0);
    customer.addAccount(account);

    account.deposit(1000.0);
    account.withdraw(500.0);

    System.out.println(bank.getCustomersInfoByNameOrder());
    System.out.println(account.getTransactionHistory());
  }
}
