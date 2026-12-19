public class Application {
    private String applicationID;
    private String status;

    public Application(String applicationID, String status) {
        setApplicationID(applicationID);
        setStatus(status);
    }

    public String getApplicationID() {
        return applicationID;
    }

    public void setApplicationID(String applicationID) {
        if (applicationID == null || applicationID.trim().isEmpty()) {
            throw new IllegalArgumentException("Application ID cannot be empty");
        }
        this.applicationID = applicationID.trim();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Application status cannot be empty");
        }
        this.status = status.trim();
    }

    public boolean validate() {
        return applicationID != null && !applicationID.isEmpty()
                && status != null && !status.isEmpty();
    }

    public boolean submit() {
        if (!validate()) {
            throw new IllegalStateException("Application is not valid and cannot be submitted");
        }
        if ("Submitted".equalsIgnoreCase(status)) {
            throw new IllegalStateException(
                    "Application " + applicationID + " was already submitted");
        }
        status = "Submitted";
        System.out.println("Application " + applicationID + " submitted.");
        return true;
    }

    public void updateStatus(String status) {
        setStatus(status);
        System.out.println("Application " + applicationID + " status is now: " + this.status);
    }
}
