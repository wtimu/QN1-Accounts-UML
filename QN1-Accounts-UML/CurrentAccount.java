public class CurrentAccount extends Account {
    private double overdraftLimit;
    
    public CurrentAccount(String accountNumber, double initialBalance, double overdraftLimit) {
        super(accountNumber, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }
    
    public CurrentAccount(String accountNumber, double initialBalance, 
                         Customer customer, double overdraftLimit) {
        super(accountNumber, initialBalance, customer);
        this.overdraftLimit = overdraftLimit;
    }
    
    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            return;
        }
        double minAllowedBalance = -overdraftLimit;
        if ((balance - amount) < minAllowedBalance) {
            throw new InsufficientFundsException(
                "Would exceed overdraft limit",
                balance,
                amount,
                (Math.abs(balance - amount) - overdraftLimit)
            );
        }
        balance -= amount;
    }
    
    public double getOverdraftLimit() {
        return overdraftLimit;
    }
}