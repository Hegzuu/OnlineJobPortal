public class Onsite implements CompanyLocation {
    private String location;
    private double workingHours;
    private double commuteHours;

    public Onsite(String location, double workingHours) {
        this(location, workingHours, 1.0);
    }

    public Onsite(String location, double workingHours, double commuteHours) {
        setLocation(location);
        setWorkingHours(workingHours);
        setCommuteHours(commuteHours);
    }

    public String getLocation() { return location; }

    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Location cannot be empty");
        }
        this.location = location.trim();
    }

    public double getWorkingHours() { return workingHours; }

    public void setWorkingHours(double workingHours) {
        if (!Double.isFinite(workingHours) || workingHours <= 0 || workingHours > 24) {
            throw new IllegalArgumentException("Working hours must be between 0 and 24");
        }
        this.workingHours = workingHours;
    }

    public double getCommuteHours() { return commuteHours; }

    public void setCommuteHours(double commuteHours) {
        if (!Double.isFinite(commuteHours) || commuteHours < 0) {
            throw new IllegalArgumentException("Commute hours cannot be negative");
        }
        this.commuteHours = commuteHours;
    }

    @Override
    public double calculateWorkingHours() {
        // Onsite work adds the daily commute on top of the scheduled hours,
        // unlike Remote which has no commute.
        return workingHours + commuteHours;
    }

    @Override
    public String getLocationType() {
        return "Onsite (" + location + ")";
    }
}
