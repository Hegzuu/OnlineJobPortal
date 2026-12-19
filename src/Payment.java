public abstract class Payment implements Payable {
    private String paymentID;
    private double amount;
    private String status;

    protected Payment(String paymentID, double amount) {
        setPaymentID(paymentID);
        setAmount(amount);
        this.status = "PENDING";
    }

    public String getPaymentID() { return paymentID; }

    public void setPaymentID(String paymentID) {
        if (paymentID == null || paymentID.trim().isEmpty()) {
            throw new IllegalArgumentException("Payment ID cannot be empty");
        }
        this.paymentID = paymentID.trim();
    }

    public double getAmount() { return amount; }

    public void setAmount(double amount) {
        if (isCompleted()) throw new IllegalStateException("Amount cannot change after payment is completed");
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        this.amount = amount;
    }

    public String getStatus() { return status; }

    protected void markCompleted() { this.status = "COMPLETED"; }
    protected void markFailed() { this.status = "FAILED"; }

    public boolean isCompleted() { return "COMPLETED".equalsIgnoreCase(status); }

    protected boolean checkAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (isCompleted()) throw new IllegalStateException("Payment " + paymentID + " was already completed");
        return Math.abs(amount - getAmount()) <= 0.001;
    }

    @Override
    public abstract boolean processPayment(double amount);
}
