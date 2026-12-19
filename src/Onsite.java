
public class Onsite implements CompanyLocation {

    private String location;
    private double workingHours;

    public Onsite(String location, double workingHours) {
        setLocation(location);
        setWorkingHours(workingHours);
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Location cannot be empty"
            );
        }

        this.location = location.trim();
    }

    public double getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(double workingHours) {
        if (!Double.isFinite(workingHours) || workingHours <= 0) {
            throw new IllegalArgumentException(
                "Working hours must be greater than zero"
            );
        }

        this.workingHours = workingHours;
    }

    @Override
    public double calculateWorkingHours() {
        return workingHours;
    }
}
