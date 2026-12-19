public class Experience {
    private String level;
    private double minYears;
    private double bonusRate;
    private int daysOff;

    public Experience(String level, double minYears, double bonusRate, int daysOff) {
        setLevel(level);
        setMinYears(minYears);
        setBonusRate(bonusRate);
        setDaysOff(daysOff);
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        if (level == null || level.trim().isEmpty()) {
            throw new IllegalArgumentException("Experience level cannot be empty");
        }
        this.level = level.trim();
    }

    public double getMinYears() {
        return minYears;
    }

    public void setMinYears(double minYears) {
        if (!Double.isFinite(minYears) || minYears < 0) {
            throw new IllegalArgumentException("Minimum years must be non-negative");
        }
        this.minYears = minYears;
    }

    public double getBonusRate() {
        return bonusRate;
    }

    public void setBonusRate(double bonusRate) {
        if (!Double.isFinite(bonusRate) || bonusRate < 0 || bonusRate > 1) {
            throw new IllegalArgumentException("Bonus rate must be between 0 and 1");
        }
        this.bonusRate = bonusRate;
    }

    public int getDaysOff() {
        return daysOff;
    }

    public void setDaysOff(int daysOff) {
        if (daysOff < 0) {
            throw new IllegalArgumentException("Days off cannot be negative");
        }
        this.daysOff = daysOff;
    }

    public double calculateBonus(double salary) {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException("Salary must be non-negative");
        }
        return salary * bonusRate;
    }
}
