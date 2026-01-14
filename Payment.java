public class Payment {
    private int paymentId;
    private int reservationId;
    private double amount;
    private String paymentMethod;
    private boolean isSuccessful;
    
    public Payment(int paymentId, int reservationId, double amount, String paymentMethod) {
        this.paymentId = paymentId;
        this.reservationId = reservationId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.isSuccessful = simulatePayment();
    }
    
    private boolean simulatePayment() {
        // Simulate payment processing - in real system, this would connect to payment gateway
        // For simulation, we'll assume payment always succeeds
        return true;
    }
    
    public int getPaymentId() {
        return paymentId;
    }
    
    public int getReservationId() {
        return reservationId;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public boolean isSuccessful() {
        return isSuccessful;
    }
    
    @Override
    public String toString() {
        return String.format("Payment ID: %d | Reservation ID: %d | Amount: $%.2f | Method: %s | Status: %s",
            paymentId, reservationId, amount, paymentMethod, 
            isSuccessful ? "Success" : "Failed");
    }
}
