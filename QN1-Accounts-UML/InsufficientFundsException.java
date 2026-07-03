public class InsufficientFundsException extends Exception {
    private double currentBalance;
    private double requestedAmount;
    private double shortfall;
    
    public InsufficientFundsException(String message, double currentBalance, 
                                     double requestedAmount, double shortfall) {
        super(message);
        this.currentBalance = currentBalance;
        this.requestedAmount = requestedAmount;
        this.shortfall = shortfall;
    }
    
    public double getCurrentBalance() {
        return currentBalance;
    }
    
    public double getRequestedAmount() {
        return requestedAmount;
    }
    
    public double getShortfall() {
        return shortfall;
    }
}