public abstract class Account implements Statement {
    protected String accountNumber;
    protected double balance;
    protected Customer customer;
    
    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }
    
    public Account(String accountNumber, double initialBalance, Customer customer) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.customer = customer;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
    @Override
    public String generateStatement() {
        return "Account: " + accountNumber + ", Balance: UGX " + String.format("%.2f", balance);
    }
    
    public abstract void deposit(double amount);
    public abstract void withdraw(double amount) throws InsufficientFundsException;
}