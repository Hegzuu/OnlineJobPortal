public class Company {
    private String companyID;
    private String companyName;
    private String address;

    public Company(String companyID, String companyName, String address) {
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

    public void postJob(AvailableJob job) {
        if (job == null) {
            throw new IllegalArgumentException("Job cannot be null");
        }
        System.out.println(companyName + " posted a new job:");
        job.displayDetails();
    }
}
