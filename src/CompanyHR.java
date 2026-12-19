public class CompanyHR extends Person {

    public CompanyHR(String name, double age, String password) {
        super(name, age, password);
    }

    public void displayJobRequirement(AvailableJob job) {
        if (job == null) {
            throw new IllegalArgumentException("Job cannot be null");
        }
        System.out.println("Job requirements:");
        job.displayDetails();
    }

    public void reviewApplication(Application app) {
        if (app == null) {
            throw new IllegalArgumentException("Application cannot be null");
        }
        System.out.println(getName() + " is reviewing application " + app.getApplicationID());
        app.updateStatus("Reviewed");
    }

    @Override
    public void login() {
        System.out.println("HR " + getName() + " logged in.");
    }
}
