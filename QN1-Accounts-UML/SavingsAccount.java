public class SavingsAccount extends Account {
    private double interestRate;
    
    public SavingsAccount(String accountNumber, double initialBalance, double interestRate) {
        super(accountNumber, initialBalance);
        this.interestRate = interestRate;
    }
    
    public SavingsAccount(String accountNumber, double initialBalance, 
                         Customer customer, double interestRate) {
        super(accountNumber, initialBalance, customer);
        this.interestRate = interestRate;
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
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient balance in Savings Account",
                balance,
                amount,
                amount - balance
            );
        }
        balance -= amount;
    }
    
    public void addInterest() {
        double interest = balance * (interestRate / 100);
        balance += interest;
    }
    
    public double getInterestRate() {
        return interestRate;
    }
}