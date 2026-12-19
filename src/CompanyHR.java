public class CompanyHR extends Person {
    private Company company;

    public CompanyHR(String name, int age, String password) {
        super(name, age, password);
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        if (company == null) {
            throw new IllegalArgumentException("Company cannot be null");
        }
        this.company = company;
    }

    public void displayJobRequirement(AvailableJob job) {
        if (job == null) {
            throw new IllegalArgumentException("Job cannot be null");
        }
        System.out.println("Requirements for " + job.getPositionName() + ":");
        if (job.getRequirements().isEmpty()) {
            System.out.println("No requirements listed.");
            return;
        }
        for (Requirements requirement : job.getRequirements()) {
            System.out.println("- " + requirement);
        }
    }

    public void reviewApplication(Application app) {
        requireSubmitted(app, "review");
        System.out.println(getName() + " is reviewing application " + app.getApplicationID());
        app.updateStatus("Reviewed");
    }

    public void acceptApplication(Application app) {
        requireReviewable(app, "accept");
        System.out.println(getName() + " accepted application " + app.getApplicationID());
        app.updateStatus("Accepted");
    }

    public void rejectApplication(Application app) {
        requireReviewable(app, "reject");
        System.out.println(getName() + " rejected application " + app.getApplicationID());
        app.updateStatus("Rejected");
    }

    private void requireSubmitted(Application app, String action) {
        if (app == null) {
            throw new IllegalArgumentException("Application cannot be null");
        }
        requireOwnCompany(app, action);
        if (!"Submitted".equalsIgnoreCase(app.getStatus())) {
            throw new IllegalStateException(
                    "Cannot " + action + " application " + app.getApplicationID()
                            + " because its status is " + app.getStatus()
                            + "; only Submitted applications can be reviewed");
        }
    }

    private void requireReviewable(Application app, String action) {
        if (app == null) {
            throw new IllegalArgumentException("Application cannot be null");
        }
        requireOwnCompany(app, action);
        String status = app.getStatus();
        if (!"Submitted".equalsIgnoreCase(status) && !"Reviewed".equalsIgnoreCase(status)) {
            throw new IllegalStateException(
                    "Cannot " + action + " application " + app.getApplicationID()
                            + " because its status is " + status
                            + "; only Submitted or Reviewed applications can be decided");
        }
    }

    private void requireOwnCompany(Application app, String action) {
        if (company != null && app.getJob() != null && app.getJob().getCompany() != null
                && !app.getJob().getCompany().getCompanyID().equals(company.getCompanyID())) {
            throw new IllegalStateException("Cannot " + action + " application "
                    + app.getApplicationID() + " because it belongs to another company");
        }
    }

    @Override
    public void login() {
        System.out.println("HR " + getName() + " logged in.");
    }
}
