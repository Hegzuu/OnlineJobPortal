import java.util.ArrayList;
import java.util.List;

public class User extends Person {
    private CV cv;
    private double expectedSalary;

    public User(String name, int age, String password, CV cv, double expectedSalary) {
        super(name, age, password);
        setCv(cv);
        setExpectedSalary(expectedSalary);
    }

    public CV getCv() {
        return cv;
    }

    public void setCv(CV cv) {
        if (cv == null) {
            throw new IllegalArgumentException("CV cannot be null");
        }
        this.cv = cv;
    }

    public double getExpectedSalary() {
        return expectedSalary;
    }

    public void setExpectedSalary(double expectedSalary) {
        if (!Double.isFinite(expectedSalary) || expectedSalary < 0) {
            throw new IllegalArgumentException("Expected salary cannot be negative");
        }
        this.expectedSalary = expectedSalary;
    }

    public List<AvailableJob> searchJobs(String keyword, List<AvailableJob> jobs) {
        List<AvailableJob> results = new ArrayList<>();
        if (jobs == null) {
            return results;
        }
        String key = keyword == null ? "" : keyword.trim().toLowerCase();
        for (AvailableJob job : jobs) {
            if (key.isEmpty() || job.getPositionName().toLowerCase().contains(key)) {
                results.add(job);
            }
        }
        return results;
    }

    public Application sendApplication(AvailableJob job) {
        if (job == null) {
            throw new IllegalArgumentException("Job cannot be null");
        }
        Application app = new Application(getName() + "-" + job.getJobID(), "Pending");
        System.out.println(getName() + " sent an application for " + job.getPositionName());
        app.submit();
        return app;
    }

    @Override
    public void login() {
        System.out.println("User " + getName() + " logged in.");
    }
}
