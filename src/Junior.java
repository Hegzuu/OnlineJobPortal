public class Junior extends AvailableJob {

    public Junior(String jobID, String positionName, double salary, double bonus) {
        super(jobID, positionName, salary, bonus);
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
