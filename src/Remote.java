
public class Remote implements CompanyLocation {

    private double workingHours;

    public Remote(double workingHours) {
        setWorkingHours(workingHours);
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
