import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

public class SystemManager {
    public static final double APPLICATION_FEE = 100.0;

    private final List<Company> companies = new ArrayList<>();
    private final List<User> users = new ArrayList<>();
    private final List<AvailableJob> jobs = new ArrayList<>();
    private final List<Application> applications = new ArrayList<>();
    private final List<Payment> payments = new ArrayList<>();
    private final JobSorter jobSorter = new JobSorter();
    private int nextApplicationNumber = 1;

    public void registerCompany(Company company) {
        if (company == null) throw new IllegalArgumentException("Company cannot be null");
        for (Company e : companies) if (e.getCompanyID().equals(company.getCompanyID()))
            throw new IllegalStateException("A company with ID " + company.getCompanyID() + " is already registered");
        companies.add(company);
    }

    public void registerUser(User user) {
        if (user == null) throw new IllegalArgumentException("User cannot be null");
        if (!users.contains(user)) users.add(user);
    }

    public void registerJob(AvailableJob job) {
        if (job == null) throw new IllegalArgumentException("Job cannot be null");
        for (AvailableJob e : jobs) if (e.getJobID().equals(job.getJobID()))
            throw new IllegalStateException("A job with ID " + job.getJobID() + " is already registered");
        jobs.add(job);
    }

    public AvailableJob findJobById(String jobID) {
        if (jobID == null || jobID.trim().isEmpty()) throw new IllegalArgumentException("Job ID cannot be empty");
        for (AvailableJob job : jobs) if (job.getJobID().equals(jobID.trim())) return job;
        throw new NoSuchElementException("No job found with ID " + jobID.trim());
    }

    public List<AvailableJob> searchJobs(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return new ArrayList<AvailableJob>(jobs);
        String needle = keyword.trim().toLowerCase();
        List<AvailableJob> r = new ArrayList<>();
        for (AvailableJob job : jobs) if (job.getPositionName().toLowerCase().contains(needle)) r.add(job);
        return r;
    }

    public List<AvailableJob> searchJobs(String keyword, String level, double minSalary, double maxSalary, String companyName) {
        List<AvailableJob> r = new ArrayList<>();
        for (AvailableJob job : jobs) {
            if (keyword != null && !keyword.isBlank() && !job.getPositionName().toLowerCase().contains(keyword.trim().toLowerCase())) continue;
            if (level != null && !level.isBlank() && (job.getExperience() == null || !job.getExperience().getLevel().equalsIgnoreCase(level.trim()))) continue;
            if (job.getSalary() < minSalary || job.getSalary() > maxSalary) continue;
            if (companyName != null && !companyName.isBlank() && (job.getCompany() == null || !job.getCompany().getCompanyName().equalsIgnoreCase(companyName.trim()))) continue;
            r.add(job);
        }
        return r;
    }

    public Application submitApplication(User user, String jobID) {
        if (user == null) throw new IllegalArgumentException("User cannot be null");
        AvailableJob job = findJobById(jobID);
        for (Application e : applications) if (e.getUser().getName().equalsIgnoreCase(user.getName()) && e.getJob().getJobID().equals(job.getJobID()))
            throw new IllegalStateException(user.getName() + " has already applied to job " + job.getJobID());
        registerUser(user);
        Application app = new Application("APP-" + nextApplicationNumber++, user, job);
        applications.add(app);
        return app;
    }

    public boolean processPayment(String applicationID, Payment payment) {
        if (applicationID == null || applicationID.trim().isEmpty()) throw new IllegalArgumentException("Application ID cannot be empty");
        if (payment == null) throw new IllegalArgumentException("Payment cannot be null");
        Application app = findApplicationById(applicationID.trim());
        if (!"Pending".equalsIgnoreCase(app.getStatus()))
            throw new IllegalStateException("Application " + app.getApplicationID() + " is already submitted");
        for (Payment used : payments) {
            if (used.getPaymentID().equals(payment.getPaymentID())) {
                throw new IllegalStateException("Payment " + payment.getPaymentID() + " was already used");
            }
        }
        boolean completed = payment.processPayment(APPLICATION_FEE);
        if (!completed) {
            throw new IllegalArgumentException("Application fee is " + APPLICATION_FEE
                    + ", payment amount must match it. Payment status: " + payment.getStatus());
        }
        if (completed) { payments.add(payment); app.setPayment(payment); app.submit(); }
        return completed;
    }

    public Application findApplicationById(String applicationID) {
        if (applicationID == null || applicationID.trim().isEmpty()) throw new IllegalArgumentException("Application ID cannot be empty");
        for (Application a : applications) if (a.getApplicationID().equals(applicationID.trim())) return a;
        throw new NoSuchElementException("No application found with ID " + applicationID.trim());
    }

    public void sortJobs(Comparator<? super AvailableJob> comparator) { jobSorter.sortJobs(jobs, comparator); }
    public List<Company> getCompanies() { return new ArrayList<Company>(companies); }
    public List<User> getUsers() { return new ArrayList<User>(users); }
    public List<AvailableJob> getJobs() { return new ArrayList<AvailableJob>(jobs); }
    public List<Application> getApplications() { return new ArrayList<Application>(applications); }
    public List<Payment> getPayments() { return new ArrayList<Payment>(payments); }
}
