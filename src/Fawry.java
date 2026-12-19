public class Fawry extends Payment {
    private String code;

    public Fawry(String paymentID, double amount, String code) {
        super(paymentID, amount);
        setCode(code);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Fawry code cannot be empty"
            );
        }
        this.code = code.trim();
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