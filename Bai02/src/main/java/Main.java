public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Customer customer = new Customer(123456789L, "Nguyen Van A");
        bank.getCustomerList().add(customer);

        CheckingAccount acc = new CheckingAccount(1001, 5000.0);
        customer.addAccount(acc);

        acc.deposit(1000.0);
        acc.withdraw(500.0);

        System.out.println(bank.getCustomersInfoByNameOrder());
        System.out.println(acc.getTransactionHistory());
    }
}