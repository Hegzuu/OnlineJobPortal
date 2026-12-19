public class Fawry extends Payment {
    private String referenceCode;

    public Fawry(String paymentID, double amount, String referenceCode) {
        super(paymentID, amount);
        setReferenceCode(referenceCode);
    }

    public String getReferenceCode() { return referenceCode; }

    public void setReferenceCode(String referenceCode) {
        if (referenceCode == null || referenceCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Fawry reference code cannot be empty");
        }
        this.referenceCode = referenceCode.trim();
    }

    @Override
    public boolean processPayment(double amount) {
        if (!checkAmount(amount)) { markFailed(); return false; }
        markCompleted();
        return true;
    }
}
