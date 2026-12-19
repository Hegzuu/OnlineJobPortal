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
        if (minExperience < 0) {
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
        boolean enoughExperience = cv.getExperienceYears() >= minExperience;
        boolean enoughEducation = educationRank(cv.getEducation()) >= educationRank(education);
        return enoughExperience && enoughEducation;
    }

    private int educationRank(String value) {
        String v = value.trim().toLowerCase();
        if (v.contains("phd") || v.contains("doctor")) {
            return 3;
        }
        if (v.contains("master")) {
            return 2;
        }
        if (v.contains("bachelor")) {
            return 1;
        }
        return 0;
    }

    @Override
    public String toString() {
        return description + " (Minimum experience: " + minExperience
                + " years, Education: " + education + ")";
    }
}
