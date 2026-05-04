import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SavingsAccount extends Account {
    private static final Logger logger = LoggerFactory.getLogger(SavingsAccount.class);

    private static final double MAX_WITHDRAW_LIMIT = 1000.0;
    private static final double MIN_BALANCE_LIMIT = 5000.0;

    public SavingsAccount(long accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void deposit(double amount) {
        logger.debug("Bắt đầu xử lý giao dịch nạp tiền tiết kiệm.");
        double initialBalance = getBalance();
        try {
            doDepositing(amount);
            double finalBalance = getBalance();
            Transaction t = new Transaction(
                    Transaction.TYPE_DEPOSIT_SAVINGS,
                    amount,
                    initialBalance,
                    finalBalance);
            addTransaction(t);
            logger.info("Nạp tiền vào tài khoản tiết kiệm {} thành công: +{}", getAccountNumber(), amount);
        } catch (BankException e) {
            logger.warn("Lỗi nạp tiền tiết kiệm {}: {}", getAccountNumber(), e.getMessage());
        }
    }

    @Override
    public void withdraw(double amount) {
        double initialBalance = getBalance();
        try {
            if (amount > MAX_WITHDRAW_LIMIT) {
                throw new InvalidFundingAmountException(amount);
            }
            if (initialBalance - amount < MIN_BALANCE_LIMIT) {
                throw new InsufficientFundsException(amount);
            }

            doWithdrawing(amount);
            double finalBalance = getBalance();

            Transaction t = new Transaction(
                    Transaction.TYPE_WITHDRAW_SAVINGS,
                    amount,
                    initialBalance,
                    finalBalance);
            addTransaction(t);

            logger.info("Rút tiền tài khoản tiết kiệm {} thành công: -{}. Số dư còn: {}",
                    getAccountNumber(), amount, finalBalance);
        } catch (BankException e) {
            logger.warn("Lỗi rút tiền tiết kiệm {}: {}", getAccountNumber(), e.getMessage());
        }
    }
}