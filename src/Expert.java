public class Expert extends AvailableJob {
    private int daysOff;

    public Expert(String jobID, String positionName, double salary, double bonus, int daysOff) {
        super(jobID, positionName, salary, bonus);
        setDaysOff(daysOff);
        setExperience(new Experience("Expert", 7, 0.15, daysOff));
    }

    public int getDaysOff() { return daysOff; }

    public void setDaysOff(int daysOff) {
        if (daysOff < 0) {
            throw new IllegalArgumentException("Days off cannot be negative");
        }
        this.daysOff = daysOff;
    }

    @Override
    public double calculateBonus() {
        return getExperience().calculateBonus(getSalary());
    }

    @Override
    public void displayDetails() {
        System.out.println("Level: Expert");
        super.displayDetails();
        System.out.println("Days off: " + daysOff);
    }
}
