public abstract class Payment implements Payable {
    private String paymentID;
    private double amount;
    private String status;

    protected Payment(String paymentID, double amount) {
        setPaymentID(paymentID);
        setAmount(amount);
        this.status = "PENDING";
    }

    public String getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(String paymentID) {
        if (paymentID == null || paymentID.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Payment ID cannot be empty"
            );
        }
        this.paymentID = paymentID.trim();
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero"
            );
        }
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Status cannot be empty"
            );
        }
        this.status = status.trim();
    }

    public boolean isCompleted() {
        return "COMPLETED".equalsIgnoreCase(status);
    }

    @Override
    public abstract boolean processPayment(double amount);
}