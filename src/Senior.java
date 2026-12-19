public class Senior extends AvailableJob {

    public Senior(String jobID, String positionName, double salary, double bonus) {
        super(jobID, positionName, salary, bonus);
        setExperience(new Experience("Senior", 3, 0.10, 21));
    }

    @Override
    public double calculateBonus() {
        return getExperience().calculateBonus(getSalary());
    }

    @Override
    public void displayDetails() {
        System.out.println("Level: Senior");
        super.displayDetails();
    }
}
