public class Senior extends AvailableJob {

    public Senior(String jobID, String positionName,
                  double salary, double bonus) {
        super(jobID, positionName, salary, bonus);
    }

    @Override
    public double calculateBonus() {
        return getBonus();
    }

    @Override
    public void displayDetails() {
        System.out.println("Level: Senior");
        super.displayDetails();
    }
}