public class Visa extends Payment {
    private String maskedCardNumber;

    public Visa(String paymentID, double amount, String maskedCardNumber) {
        super(paymentID, amount);
        setMaskedCardNumber(maskedCardNumber);
    }

    public String getMaskedCardNumber() { return maskedCardNumber; }

    public void setMaskedCardNumber(String maskedCardNumber) {
        if (maskedCardNumber == null || maskedCardNumber.trim().length() < 4) {
            throw new IllegalArgumentException("Masked card number must show at least the last 4 digits");
        }
        this.maskedCardNumber = maskedCardNumber.trim();
    }

    @Override
    public boolean processPayment(double amount) {
        if (!checkAmount(amount)) { markFailed(); return false; }
        markCompleted();
        return true;
    }
}
