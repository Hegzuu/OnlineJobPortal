import java.util.List;
import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        SystemManager manager = new SystemManager();
        Company company = new Company("C1", "TechCorp", "Nasr City, Cairo");
        manager.registerCompany(company);
        CompanyHR hr = new CompanyHR("Malak", 30, "hr12345");
        company.addHR(hr);
        hr.login();
        Remote remote = new Remote("Egypt", true, 8);
        company.addLocation(remote);
        Onsite onsite = new Onsite("Nasr City office", 8, 1.5);
        company.addLocation(onsite);
        System.out.println("Remote hours: " + remote.calculateWorkingHours()
                + ", Onsite hours with commute: " + onsite.calculateWorkingHours());

        Junior junior = new Junior("J1", "Junior Java Developer", 15000);
        junior.addRequirement(new Requirements("Java basics", 0, "Bachelor"));
        junior.setLocation(remote);
        Senior senior = new Senior("J2", "Senior Java Developer", 40000);
        senior.addRequirement(new Requirements("Spring Boot", 3, "Bachelor"));
        senior.setLocation(onsite);
        Expert expert = new Expert("J3", "Expert Java Architect", 70000, 25);
        expert.addRequirement(new Requirements("System design", 7, "Master"));
        for (AvailableJob job : List.of(junior, senior, expert)) {
            job.setCompany(company);
            manager.registerJob(job);
            company.postJob(job);
        }

        System.out.println("\n--- Jobs sorted by salary (highest first) ---");
        manager.sortJobs(JobSorter.bySalaryDescending());
        for (AvailableJob job : manager.getJobs()) { job.displayDetails(); System.out.println(); }

        System.out.println("--- Search: java ---");
        System.out.println("Found " + manager.searchJobs("java").size() + " jobs");
        System.out.println("Senior jobs at TechCorp: " + manager.searchJobs(null, "Senior", 0, Double.MAX_VALUE, "TechCorp").size());

        CV amrCv = new CV("Java developer", "Bachelor", 1, "CV-Amr.pdf");
        amrCv.addSkill("Java");
        User amr = new User("Amr", 22, "pass123", amrCv, 20000);
        manager.registerUser(amr);
        amr.login();
        System.out.println("Password check for Amr: " + amr.checkPassword("pass123"));
        System.out.println("Amr expected salary: " + amr.getExpectedSalary());
        System.out.println("Amr meets Junior requirement: "
                + junior.getRequirements().get(0).isMetBy(amrCv));
        System.out.println("Amr meets Senior requirement: "
                + senior.getRequirements().get(0).isMetBy(amrCv));

        System.out.println("\n--- Apply and pay ---");
        Application application = manager.submitApplication(amr, "J1");
        System.out.println("Application " + application.getApplicationID() + " status: " + application.getStatus());
        boolean paid = manager.processPayment(application.getApplicationID(),
                new Visa("P1", SystemManager.APPLICATION_FEE, "**** **** **** 1234"));
        System.out.println("Payment completed: " + paid + ", application status: " + application.getStatus());
        hr.reviewApplication(application);
        hr.acceptApplication(application);

        System.out.println("\n--- Exception handling demos ---");
        try { manager.submitApplication(amr, "J1"); } catch (IllegalStateException e) { System.out.println("Duplicate application rejected: " + e.getMessage()); }
        try { manager.findJobById("J99"); } catch (NoSuchElementException e) { System.out.println("Unknown job rejected: " + e.getMessage()); }
        try { new Junior("", "Developer", -5000); } catch (IllegalArgumentException e) { System.out.println("Invalid job rejected: " + e.getMessage()); }
        try { new User("Amr", 22, "pass123", null, -1); } catch (IllegalArgumentException e) { System.out.println("Invalid user rejected: " + e.getMessage()); }
    }
}
