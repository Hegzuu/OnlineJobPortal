public class Requirements {
    private String description;
    private double minExperience;
    private String education;

    public Requirements(String description, double minExperience, String education) {
        setDescription(description);
        setMinExperience(minExperience);
        setEducation(education);
    }

    public String getDescription() { return description; }

    public void setDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }
        this.description = description.trim();
    }

    public double getMinExperience() { return minExperience; }

    public void setMinExperience(double minExperience) {
        if (!Double.isFinite(minExperience) || minExperience < 0) {
            throw new IllegalArgumentException("Minimum experience must be a non-negative number");
        }
        this.minExperience = minExperience;
    }

    public String getEducation() { return education; }

    public void setEducation(String education) {
        if (education == null || education.trim().isEmpty()) {
            throw new IllegalArgumentException("Education cannot be empty");
        }
        this.education = education.trim();
    }

    public boolean isMetBy(CV cv) {
        if (cv == null) {
            throw new IllegalArgumentException("CV cannot be null");
        }
        return cv.getExperienceYears() >= minExperience;
    }

    @Override
    public String toString() {
        return description + " (Minimum experience: " + minExperience
                + " years, Education: " + education + ")";
    }
}
