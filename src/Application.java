public class Application {
    private String applicationID;
    private ApplicationStatus status;
    private User user;
    private AvailableJob job;
    private Payment payment;
    private boolean paymentRequired;

    public Application(String applicationID, String status) {
        setApplicationID(applicationID);
        this.status = ApplicationStatus.fromLabel(status);
        this.paymentRequired = true;
    }

    public Application(String applicationID, User user, AvailableJob job) {
        setApplicationID(applicationID);
        setUser(user);
        setJob(job);
        this.status = ApplicationStatus.PENDING;
        this.paymentRequired = true;
    }

    public String getApplicationID() { return applicationID; }

    public void setApplicationID(String applicationID) {
        if (applicationID == null || applicationID.trim().isEmpty()) {
            throw new IllegalArgumentException("Application ID cannot be empty");
        }
        this.applicationID = applicationID.trim();
    }

    public String getStatus() { return status.getLabel(); }
    public ApplicationStatus getApplicationStatus() { return status; }

    public User getUser() { return user; }
    public void setUser(User user) {
        if (user == null) throw new IllegalArgumentException("User cannot be null");
        this.user = user;
    }

    public AvailableJob getJob() { return job; }
    public void setJob(AvailableJob job) {
        if (job == null) throw new IllegalArgumentException("Job cannot be null");
        this.job = job;
    }

    public Payment getPayment() { return payment; }
    public void setPayment(Payment payment) { this.payment = payment; }

    public boolean isPaymentRequired() { return paymentRequired; }
    public void setPaymentRequired(boolean paymentRequired) { this.paymentRequired = paymentRequired; }

    public boolean validate() {
        return applicationID != null && !applicationID.isEmpty() && status != null;
    }

    public boolean submit() {
        if (!validate()) throw new IllegalStateException("Application is not valid and cannot be submitted");
        if (paymentRequired && (payment == null || !payment.isCompleted())) {
            throw new IllegalStateException("Application " + applicationID + " cannot be submitted before payment is completed");
        }
        moveTo(ApplicationStatus.SUBMITTED);
        System.out.println("Application " + applicationID + " submitted.");
        return true;
    }

    public void updateStatus(String status) { moveTo(ApplicationStatus.fromLabel(status)); }

    private void moveTo(ApplicationStatus next) {
        if (!this.status.canMoveTo(next)) {
            throw new IllegalStateException("Application " + applicationID + " cannot move from " + this.status.getLabel() + " to " + next.getLabel());
        }
        this.status = next;
        System.out.println("Application " + applicationID + " status is now: " + this.status.getLabel());
    }
}
