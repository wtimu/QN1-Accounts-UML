public class Main {
    public static void main(String[] args) {
        System.out.println("+++ COMMUNITY BANK +++\n");
        
        // Create customer
        Customer customer = new Customer("CUS001", "Wanume Timothy");
        System.out.println("Customer: " + customer.getName() + " (ID: " + customer.getCustomerId() + ")\n");
        
        // Create accounts
        SavingsAccount sa = new SavingsAccount("SAV001", 700000, customer, 5.0);
        CurrentAccount ca = new CurrentAccount("CUR001", 300000, customer, 100000);
        
        // Add accounts to customer
        customer.addAccount(sa);
        customer.addAccount(ca);
        
        // Display initial status
        System.out.println("=== Original Account Status ===");
        System.out.println(sa.generateStatement());
        System.out.println(ca.generateStatement());
        System.out.println("Total worth: UGX " + String.format("%.2f", customer.totalWorth()));
        System.out.println();
        
        // Add interest to savings account
        System.out.println("=== Adding Interest to Savings Account ===");
        double oldBalance = sa.getBalance();
        sa.addInterest();
        double interestEarned = sa.getBalance() - oldBalance;
        System.out.println("Interest rate: 5.0%");
        System.out.println("   Interest earned: UGX " + String.format("%.2f", interestEarned));
        System.out.println("   New balance: UGX " + String.format("%.2f", sa.getBalance()));
        System.out.println();
        
        // Withdraw from current account (successful - goes into overdraft)
        System.out.println("=== Withdrawing UGX 250,000 from Current Account ===");
        try {
            ca.withdraw(250000);
            System.out.println("Withdrawal successful!");
            System.out.println("   New balance: UGX " + String.format("%.2f", ca.getBalance()));
            if (ca.getBalance() < 0) {
                System.out.println("   Account is now in overdraft by UGX " + 
                                  String.format("%.2f", Math.abs(ca.getBalance())));
                System.out.println("   Overdraft remaining: UGX " + 
                                  String.format("%.2f", (ca.getOverdraftLimit() + ca.getBalance())));
            }
        } catch (InsufficientFundsException e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }
        System.out.println();
        
        // Final summary after successful operations
        System.out.println("=== Final Account Summary (After Interest and Withdrawal) ===");
        System.out.println(sa.generateStatement());
        System.out.println(ca.generateStatement());
        System.out.println("Total worth: UGX " + String.format("%.2f", customer.totalWorth()));
        System.out.println();
        
        // Savings withdrawal exceeding balance 
        System.out.println("=== Attempting to withdraw more than balance from Savings Account ===");
        System.out.println("   Current balance: UGX " + String.format("%.2f", sa.getBalance()));
        try {
            sa.withdraw(900000);
            System.out.println("  Withdrawal successful! ");
        } catch (InsufficientFundsException e) {
            System.out.println("   WITHDRAWAL DENIED:");
            System.out.println("      Reason: " + e.getMessage());
            System.out.println("      Requested: UGX " + String.format("%.2f", e.getRequestedAmount()));
            System.out.println("      Available: UGX " + String.format("%.2f", e.getCurrentBalance()));
            System.out.println("      Shortfall: UGX " + String.format("%.2f", e.getShortfall()));
        }
        
        
        // Current withdrawal exceeding overdraft limit 
        System.out.println("=== Attempting to withdraw UGX 350,000 from Current Account ===");
        System.out.println("   Current balance: UGX " + String.format("%.2f", ca.getBalance()));
        System.out.println("   Overdraft limit: UGX " + String.format("%.2f", ca.getOverdraftLimit()));
        try {
            ca.withdraw(350000);
            System.out.println("   Withdrawal successful! ");
        } catch (InsufficientFundsException e) {
            System.out.println("   WITHDRAWAL DENIED:");
            System.out.println("      Reason: " + e.getMessage());
            System.out.println("      Requested: UGX " + String.format("%.2f", e.getRequestedAmount()));
            System.out.println("      Current balance: UGX " + String.format("%.2f", e.getCurrentBalance()));
            System.out.println("      Overdraft limit: UGX " + String.format("%.2f", ca.getOverdraftLimit()));
            System.out.println("      Shortfall: UGX " + String.format("%.2f", e.getShortfall()));
        }

        
        // Current withdrawal exactly at overdraft limit 
        System.out.println("=== Attempt to withdraw UGX 150,000 from Current Account ===");
        System.out.println("   Current balance: UGX " + String.format("%.2f", ca.getBalance()));

        try {
            ca.withdraw(150000);
            System.out.println("   Withdrawal successful!");
            System.out.println("   New balance: UGX " + String.format("%.2f", ca.getBalance()));
            if (ca.getBalance() < 0) {
                System.out.println("   Account is now in overdraft by UGX " + 
                                  String.format("%.2f", Math.abs(ca.getBalance())));
                System.out.println("   Overdraft remaining: UGX " + 
                                  String.format("%.2f", (ca.getOverdraftLimit() + ca.getBalance())));
            }
        } catch (InsufficientFundsException e) {
            System.out.println("   Withdrawal failed: " + e.getMessage());
        }
        System.out.println();
        
        // FINAL TOTAL WORTH
        System.out.println("=== FINAL TOTAL WORTH ===");
        System.out.println("Savings Account: UGX " + String.format("%.2f", sa.getBalance()));
        System.out.println("Current Account: UGX " + String.format("%.2f", ca.getBalance()));

        System.out.println("Total Customer Worth: UGX " + 
                          String.format("%.2f", customer.totalWorth()));
    }
}