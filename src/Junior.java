public class Junior extends AvailableJob {

    public Junior(String jobID, String positionName, double salary) {
        super(jobID, positionName, salary);
        setExperience(new Experience("Junior", 0, 0.05, 14));
    }

    @Override
    public double calculateBonus() {
        return getExperience().calculateBonus(getSalary());
    }

    @Override
    public void displayDetails() {
        System.out.println("Level: Junior");
        super.displayDetails();
    }
}
