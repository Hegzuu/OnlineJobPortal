import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Company {
    private String companyID;
    private String companyName;
    private String address;
    private final List<CompanyHR> hrList;
    private final List<AvailableJob> jobs;
    private final List<CompanyLocation> locations;

    public Company(String companyID, String companyName, String address) {
        this.hrList = new ArrayList<>();
        this.jobs = new ArrayList<>();
        this.locations = new ArrayList<>();
        setCompanyID(companyID);
        setCompanyName(companyName);
        setAddress(address);
    }

    public String getCompanyID() {
        return companyID;
    }

    public void setCompanyID(String companyID) {
        if (companyID == null || companyID.trim().isEmpty()) {
            throw new IllegalArgumentException("Company ID cannot be empty");
        }
        this.companyID = companyID.trim();
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new IllegalArgumentException("Company name cannot be empty");
        }
        this.companyName = companyName.trim();
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Company address cannot be empty");
        }
        this.address = address.trim();
    }

    public List<CompanyHR> getHrList() {
        return Collections.unmodifiableList(hrList);
    }

    public void addHR(CompanyHR hr) {
        if (hr == null) {
            throw new IllegalArgumentException("HR cannot be null");
        }
        if (!hrList.contains(hr)) {
            hrList.add(hr);
        }
        hr.setCompany(this);
    }

    public List<AvailableJob> getJobs() {
        return Collections.unmodifiableList(jobs);
    }

    public void postJob(AvailableJob job) {
        if (job == null) {
            throw new IllegalArgumentException("Job cannot be null");
        }
        for (AvailableJob existing : jobs) {
            if (existing.getJobID().equals(job.getJobID())) {
                throw new IllegalArgumentException(
                        "Job " + job.getJobID() + " is already posted by " + companyName);
            }
        }
        jobs.add(job);
        System.out.println(companyName + " posted a new job:");
        job.displayDetails();
    }

    public List<CompanyLocation> getLocations() {
        return Collections.unmodifiableList(locations);
    }

    public void addLocation(CompanyLocation location) {
        if (location == null) {
            throw new IllegalArgumentException("Location cannot be null");
        }
        if (!locations.contains(location)) {
            locations.add(location);
        }
    }
}
