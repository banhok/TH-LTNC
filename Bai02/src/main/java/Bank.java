import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Manages customers and their bank accounts. */
public class Bank {
  private static final Logger logger = LoggerFactory.getLogger(Bank.class);
  private static final String ID_PATTERN = "\\d{9}";

  private List<Customer> customerList;

  /** Creates an empty bank. */
  public Bank() {
    this.customerList = new ArrayList<>();
  }

  /** Returns the customer list. */
  public List<Customer> getCustomerList() {
    return customerList;
  }

  /** Replaces the customer list, using an empty list when the input is null. */
  public void setCustomerList(List<Customer> customerList) {
    if (customerList == null) {
      this.customerList = new ArrayList<>();
    } else {
      this.customerList = customerList;
    }
  }

  /**
   * Reads customers and accounts from an input stream.
   *
   * @param inputStream stream containing customer and account data
   */
  public void readCustomerList(InputStream inputStream) {
    logger.debug("Start reading customer data");
    if (inputStream == null) {
      return;
    }

    try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
      String line;
      Customer current = null;

      while ((line = reader.readLine()) != null) {
        line = line.trim();
        if (line.isEmpty()) {
          continue;
        }

        int lastSpaceIndex = line.lastIndexOf(' ');
        if (lastSpaceIndex <= 0) {
          continue;
        }

        String token = line.substring(lastSpaceIndex + 1).trim();
        if (token.matches(ID_PATTERN)) {
          String name = line.substring(0, lastSpaceIndex).trim();
          current = new Customer(Long.parseLong(token), name);
          customerList.add(current);
          logger.info("Added customer {}", name);
        } else if (current != null) {
          addAccountFromLine(current, line);
        }
      }
    } catch (Exception e) {
      logger.error("Failed to read customer data", e);
    }
  }

  private void addAccountFromLine(Customer customer, String line) {
    String[] parts = line.split("\\s+");
    if (parts.length < 3) {
      return;
    }

    long accountNumber = Long.parseLong(parts[0]);
    double balance = Double.parseDouble(parts[2]);

    if (Account.CHECKING_TYPE.equals(parts[1])) {
      customer.addAccount(new CheckingAccount(accountNumber, balance));
    } else if (Account.SAVINGS_TYPE.equals(parts[1])) {
      customer.addAccount(new SavingsAccount(accountNumber, balance));
    }
  }

  /** Returns customer information sorted by ID number. */
  public String getCustomersInfoByIdOrder() {
    List<Customer> copyList = new ArrayList<>(customerList);
    copyList.sort(Comparator.comparingLong(Customer::getIdNumber));

    StringBuilder result = new StringBuilder();
    for (int i = 0; i < copyList.size(); i++) {
      result.append(copyList.get(i).getCustomerInfo());
      if (i < copyList.size() - 1) {
        result.append("\n");
      }
    }
    return result.toString();
  }

  /** Returns customer information sorted by full name, then ID number. */
  public String getCustomersInfoByNameOrder() {
    List<Customer> copyList = new ArrayList<>(customerList);
    copyList.sort(
        (c1, c2) -> {
          int nameCompare = c1.getFullName().compareTo(c2.getFullName());
          if (nameCompare != 0) {
            return nameCompare;
          }
          return Long.compare(c1.getIdNumber(), c2.getIdNumber());
        });

    StringBuilder result = new StringBuilder();
    for (Customer customer : copyList) {
      result.append(customer.getCustomerInfo()).append("\n");
    }
    return result.toString().trim();
  }
}
