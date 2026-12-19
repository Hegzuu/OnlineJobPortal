public class Visa extends Payment {
    private String pin;

    public Visa(String paymentID, double amount, String pin) {
        super(paymentID, amount);
        setPin(pin);
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        if (pin == null || pin.trim().isEmpty()) {
            throw new IllegalArgumentException("PIN cannot be empty");
        }
        this.pin = pin.trim();
    }

    @Override
    public boolean processPayment(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero"
            );
        }

        if (Math.abs(amount - getAmount()) > 0.001) {
            return false;
        }

        setStatus("COMPLETED");
        return true;
    }
}