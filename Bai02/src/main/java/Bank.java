import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Bank {
    private static final Logger logger = LoggerFactory.getLogger(Bank.class);
    private static final String ID_PATTERN = "\\d{9}";

    private List<Customer> customerList;

    public Bank() {
        this.customerList = new ArrayList<>();
    }

    public List<Customer> getCustomerList() {
        return customerList;
    }

    public void setCustomerList(List<Customer> customerList) {
        if (customerList == null) {
            this.customerList = new ArrayList<>();
        } else {
            this.customerList = customerList;
        }
    }

    /**
     * Đọc danh sách khách hàng từ luồng đầu vào.
     *
     * @param inputStream Luồng dữ liệu đầu vào chứa thông tin khách hàng
     */
    public void readCustomerList(InputStream inputStream) {
        logger.debug("Bắt đầu đọc dữ liệu khách hàng...");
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
                if (lastSpaceIndex > 0) {
                    String token = line.substring(lastSpaceIndex + 1).trim();

                    if (token.matches(ID_PATTERN)) {
                        String name = line.substring(0, lastSpaceIndex).trim();
                        current = new Customer(Long.parseLong(token), name);
                        customerList.add(current);
                        logger.info("Thêm khách hàng thành công: {}", name);
                    } else if (current != null) {
                        String[] parts = line.split("\\s+");
                        if (parts.length >= 3) {
                            long accountNumber = Long.parseLong(parts[0]);
                            double balance = Double.parseDouble(parts[2]);

                            if (Account.CHECKING_TYPE.equals(parts[1])) {
                                current.addAccount(new CheckingAccount(accountNumber, balance));
                            } else if (Account.SAVINGS_TYPE.equals(parts[1])) {
                                current.addAccount(new SavingsAccount(accountNumber, balance));
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            logger.error("Lỗi trong quá trình đọc file: ", e);
        }
    }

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

    public String getCustomersInfoByNameOrder() {
        List<Customer> copyList = new ArrayList<>(customerList);
        copyList.sort((c1, c2) -> {
            int nameCompare = c1.getFullName().compareTo(c2.getFullName());
            if (nameCompare != 0) {
                return nameCompare;
            }
            return Long.compare(c1.getIdNumber(), c2.getIdNumber());
        });

        StringBuilder result = new StringBuilder();
        for (Customer c : copyList) {
            result.append(c.getCustomerInfo()).append("\n");
        }
        return result.toString().trim();
    }
}