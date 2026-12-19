import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * Central manager of the Online Job Portal.
 * Keeps the registered companies, jobs, applications and payments,
 * and coordinates searching, applying and paying.
 */
public class SystemManager {
    private final List<Company> companies;
    private final List<AvailableJob> jobs;
    private final List<Application> applications;
    private final List<Payment> payments;
    private final JobSorter jobSorter;

    // The Application class itself only stores an ID and a status,
    // so the manager remembers which user applied to which job.
    private final Map<String, User> applicationUsers;
    private final Map<String, AvailableJob> applicationJobs;
    private int nextApplicationNumber;

    public SystemManager() {
        this.companies = new ArrayList<>();
        this.jobs = new ArrayList<>();
        this.applications = new ArrayList<>();
        this.payments = new ArrayList<>();
        this.jobSorter = new JobSorter();
        this.applicationUsers = new HashMap<>();
        this.applicationJobs = new HashMap<>();
        this.nextApplicationNumber = 1;
    }

    public void registerCompany(Company company) {
        if (company == null) {
            throw new IllegalArgumentException("Company cannot be null");
        }
        for (Company existing : companies) {
            if (existing.getCompanyID().equals(company.getCompanyID())) {
                throw new IllegalStateException(
                        "A company with ID " + company.getCompanyID() + " is already registered");
            }
        }
        companies.add(company);
    }

    public void registerJob(AvailableJob job) {
        if (job == null) {
            throw new IllegalArgumentException("Job cannot be null");
        }
        for (AvailableJob existing : jobs) {
            if (existing.getJobID().equals(job.getJobID())) {
                throw new IllegalStateException(
                        "A job with ID " + job.getJobID() + " is already registered");
            }
        }
        jobs.add(job);
    }

    public AvailableJob findJobById(String jobID) {
        if (jobID == null || jobID.trim().isEmpty()) {
            throw new IllegalArgumentException("Job ID cannot be empty");
        }
        for (AvailableJob job : jobs) {
            if (job.getJobID().equals(jobID.trim())) {
                return job;
            }
        }
        throw new NoSuchElementException("No job found with ID " + jobID.trim());
    }

    public List<AvailableJob> searchJobs(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            throw new IllegalArgumentException("Search keyword cannot be empty");
        }
        String needle = keyword.trim().toLowerCase();
        List<AvailableJob> results = new ArrayList<>();
        for (AvailableJob job : jobs) {
            if (job.getPositionName().toLowerCase().contains(needle)) {
                results.add(job);
            }
        }
        return results;
    }

    /**
     * Creates an application in "Pending" status. Following the UML note,
     * the application is only received ("Submitted") after its payment
     * is completed through processPayment.
     */
    public Application submitApplication(User user, String jobID) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }
        AvailableJob job = findJobById(jobID);

        for (Application existing : applications) {
            boolean sameUser = applicationUsers.get(existing.getApplicationID()) == user;
            boolean sameJob = applicationJobs.get(existing.getApplicationID()) == job;
            if (sameUser && sameJob) {
                throw new IllegalStateException(
                        user.getName() + " has already applied to job " + job.getJobID());
            }
        }

        Application application =
                new Application("APP-" + nextApplicationNumber++, "Pending");
        applications.add(application);
        applicationUsers.put(application.getApplicationID(), user);
        applicationJobs.put(application.getApplicationID(), job);
        return application;
    }

    /**
     * Processes the payment of an application. Only when the payment
     * succeeds does the application become "Submitted" (received).
     *
     * @return true if the payment completed, false if it was rejected
     *         (for example a wrong amount)
     */
    public boolean processPayment(String applicationID, Payment payment) {
        if (applicationID == null || applicationID.trim().isEmpty()) {
            throw new IllegalArgumentException("Application ID cannot be empty");
        }
        if (payment == null) {
            throw new IllegalArgumentException("Payment cannot be null");
        }

        Application application = findApplicationById(applicationID.trim());

        if ("Submitted".equalsIgnoreCase(application.getStatus())) {
            throw new IllegalStateException(
                    "Application " + application.getApplicationID() + " is already submitted");
        }
        if (payments.contains(payment)) {
            throw new IllegalStateException(
                    "Payment " + payment.getPaymentID() + " was already used");
        }

        boolean completed = payment.processPayment(payment.getAmount());
        if (completed) {
            payments.add(payment);
            application.updateStatus("Submitted");
        }
        return completed;
    }

    public Application findApplicationById(String applicationID) {
        if (applicationID == null || applicationID.trim().isEmpty()) {
            throw new IllegalArgumentException("Application ID cannot be empty");
        }
        for (Application application : applications) {
            if (application.getApplicationID().equals(applicationID.trim())) {
                return application;
            }
        }
        throw new NoSuchElementException(
                "No application found with ID " + applicationID.trim());
    }

    /** Sorts the registered jobs using the generic JobSorter. */
    public void sortJobs(Comparator<? super AvailableJob> comparator) {
        jobSorter.sortJobs(jobs, comparator);
    }

    public List<Company> getCompanies() {
        return Collections.unmodifiableList(companies);
    }

    public List<AvailableJob> getJobs() {
        return Collections.unmodifiableList(jobs);
    }

    public List<Application> getApplications() {
        return Collections.unmodifiableList(applications);
    }

    public List<Payment> getPayments() {
        return Collections.unmodifiableList(payments);
    }
}
