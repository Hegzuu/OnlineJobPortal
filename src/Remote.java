public class Remote implements CompanyLocation {
    private String country;
    private boolean insideCountry;
    private double workingHours;

    public Remote(double workingHours) {
        this("Egypt", true, workingHours);
    }

    public Remote(String country, boolean insideCountry, double workingHours) {
        setCountry(country);
        this.insideCountry = insideCountry;
        setWorkingHours(workingHours);
    }

    public String getCountry() { return country; }

    public void setCountry(String country) {
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Country cannot be empty");
        }
        this.country = country.trim();
    }

    public boolean isInsideCountry() { return insideCountry; }

    public void setInsideCountry(boolean insideCountry) {
        this.insideCountry = insideCountry;
    }

    public double getWorkingHours() { return workingHours; }

    public void setWorkingHours(double workingHours) {
        if (!Double.isFinite(workingHours) || workingHours <= 0 || workingHours > 24) {
            throw new IllegalArgumentException("Working hours must be between 0 and 24");
        }
        this.workingHours = workingHours;
    }

    @Override
    public double calculateWorkingHours() {
        // Remote work is flexible and has no commute, so the full
        // scheduled hours are the actual working hours.
        return workingHours;
    }

    @Override
    public String getLocationType() {
        return insideCountry ? "Remote (inside " + country + ")"
                : "Remote (outside " + country + ")";
    }
}
