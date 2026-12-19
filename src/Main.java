import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Demo / smoke test for the Online Job Portal.
 * Shows the full flow and how invalid input is handled with exceptions.
 */
public class Main {
    public static void main(String[] args) {
        SystemManager manager = new SystemManager();

        Company company = new Company("C1", "TechCorp", "Nasr City, Cairo");
        manager.registerCompany(company);

        CompanyHR hr = new CompanyHR("Malak", 30, "hr123");
        hr.login();

        Junior junior = new Junior("J1", "Junior Java Developer", 15000, 1000);
        junior.addRequirement(new Requirements("Java basics", 0, "Bachelor"));
        Senior senior = new Senior("J2", "Senior Java Developer", 40000, 5000);
        senior.addRequirement(new Requirements("Spring Boot", 3, "Bachelor"));
        Expert expert = new Expert("J3", "Expert Java Architect", 70000, 12000, 25);
        expert.addRequirement(new Requirements("System design", 7, "Master"));

        manager.registerJob(junior);
        manager.registerJob(senior);
        manager.registerJob(expert);
        company.postJob(senior);

        System.out.println("\n--- Jobs sorted by salary (highest first) ---");
        manager.sortJobs(Comparator.comparingDouble(AvailableJob::getSalary).reversed());
        for (AvailableJob job : manager.getJobs()) {
            job.displayDetails();
            System.out.println();
        }

        System.out.println("--- Search: java ---");
        List<AvailableJob> found = manager.searchJobs("java");
        System.out.println("Found " + found.size() + " jobs");

        User amr = new User("Amr", 22, "pass123", "CV-Amr.pdf", 20000);
        amr.login();

        System.out.println("\n--- Apply and pay ---");
        Application application = manager.submitApplication(amr, "J1");
        System.out.println("Application " + application.getApplicationID()
                + " status: " + application.getStatus());

        boolean paid = manager.processPayment(
                application.getApplicationID(), new Fawry("P1", 100, "FW-12345"));
        System.out.println("Payment completed: " + paid
                + ", application status: " + application.getStatus());

        hr.reviewApplication(application);

        System.out.println("\n--- Exception handling demos ---");
        try {
            manager.submitApplication(amr, "J1");
        } catch (IllegalStateException e) {
            System.out.println("Duplicate application rejected: " + e.getMessage());
        }
        try {
            manager.findJobById("J99");
        } catch (NoSuchElementException e) {
            System.out.println("Unknown job rejected: " + e.getMessage());
        }
        try {
            new Junior("", "Developer", -5000, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid job rejected: " + e.getMessage());
        }
        try {
            new User("Amr", 22, "pass123", "", -1);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid user rejected: " + e.getMessage());
        }
    }
}
