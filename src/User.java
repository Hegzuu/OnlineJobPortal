public class User extends Person {
    private String CV;
    private double expectedSalary;

    public User(String name, double age, String password, String CV, double expectedSalary) {
        super(name, age, password);
        setCV(CV);
        setExpectedSalary(expectedSalary);
    }

    public String getCV() {
        return CV;
    }

    public void setCV(String CV) {
        if (CV == null || CV.trim().isEmpty()) {
            throw new IllegalArgumentException("CV cannot be empty");
        }
        this.CV = CV.trim();
    }

    public double getExpectedSalary() {
        return expectedSalary;
    }

    public void setExpectedSalary(double expectedSalary) {
        if (!Double.isFinite(expectedSalary) || expectedSalary < 0) {
            throw new IllegalArgumentException("Expected salary must be a non-negative number");
        }
        this.expectedSalary = expectedSalary;
    }

    public void searchJob() {
        System.out.println(getName() + " is searching for jobs...");
    }

    public void sendApplication(AvailableJob job) {
        if (job == null) {
            throw new IllegalArgumentException("Job cannot be null");
        }
        Application app = new Application(getName() + "-" + job.getJobID(), "Pending");
        System.out.println(getName() + " sent an application for " + job.getPositionName());
        app.submit();
    }

    @Override
    public void login() {
        System.out.println("User " + getName() + " logged in.");
    }
}
