import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class AvailableJob {
    private String jobID;
    private String positionName;
    private double salary;
    private double bonus;
    private Company company;
    private CompanyLocation location;
    private Experience experience;
    private final List<Requirements> requirements;

    public AvailableJob(String jobID, String positionName, double salary, double bonus) {
        this.requirements = new ArrayList<>();
        setJobID(jobID);
        setPositionName(positionName);
        setSalary(salary);
        setBonus(bonus);
    }

    public String getJobID() { return jobID; }

    public void setJobID(String jobID) {
        if (jobID == null || jobID.trim().isEmpty()) {
            throw new IllegalArgumentException("Job ID cannot be empty");
        }
        this.jobID = jobID.trim();
    }

    public String getPositionName() { return positionName; }

    public void setPositionName(String positionName) {
        if (positionName == null || positionName.trim().isEmpty()) {
            throw new IllegalArgumentException("Position name cannot be empty");
        }
        this.positionName = positionName.trim();
    }

    public double getSalary() { return salary; }

    public void setSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException("Salary must be non-negative");
        }
        this.salary = salary;
    }

    public double getBonus() { return bonus; }

    public void setBonus(double bonus) {
        if (!Double.isFinite(bonus) || bonus < 0) {
            throw new IllegalArgumentException("Bonus must be non-negative");
        }
        this.bonus = bonus;
    }

    public Company getCompany() { return company; }

    public void setCompany(Company company) {
        if (company == null) {
            throw new IllegalArgumentException("Company cannot be null");
        }
        this.company = company;
    }

    public CompanyLocation getLocation() { return location; }

    public void setLocation(CompanyLocation location) {
        if (location == null) {
            throw new IllegalArgumentException("Location cannot be null");
        }
        this.location = location;
    }

    public Experience getExperience() { return experience; }

    public void setExperience(Experience experience) {
        if (experience == null) {
            throw new IllegalArgumentException("Experience cannot be null");
        }
        this.experience = experience;
    }

    public List<Requirements> getRequirements() {
        return Collections.unmodifiableList(requirements);
    }

    public void addRequirement(Requirements requirement) {
        if (requirement == null) {
            throw new IllegalArgumentException("Requirement cannot be null");
        }
        requirements.add(requirement);
    }

    public abstract double calculateBonus();

    public void displayDetails() {
        System.out.println("Job ID: " + jobID);
        System.out.println("Position: " + positionName);
        if (company != null) {
            System.out.println("Company: " + company.getCompanyName());
        }
        if (experience != null) {
            System.out.println("Experience level: " + experience.getLevel()
                    + " (min " + experience.getMinYears() + " years)");
        }
        if (location != null) {
            System.out.println("Working hours: " + location.calculateWorkingHours());
        }
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + calculateBonus());
        System.out.println("Requirements:");
        if (requirements.isEmpty()) {
            System.out.println("No requirements added");
        } else {
            for (Requirements requirement : requirements) {
                System.out.println("- " + requirement);
            }
        }
    }
}
