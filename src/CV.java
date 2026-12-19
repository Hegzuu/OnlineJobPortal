import java.util.ArrayList;
import java.util.List;

public class CV {
    private String summary;
    private String education;
    private List<String> skills;
    private double experienceYears;
    private String filePath;

    public CV(String summary, String education, double experienceYears, String filePath) {
        setSummary(summary);
        setEducation(education);
        this.skills = new ArrayList<>();
        setExperienceYears(experienceYears);
        this.filePath = filePath;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        if (summary == null || summary.trim().isEmpty()) {
            throw new IllegalArgumentException("Summary cannot be empty");
        }
        this.summary = summary.trim();
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        if (education == null || education.trim().isEmpty()) {
            throw new IllegalArgumentException("Education cannot be empty");
        }
        this.education = education.trim();
    }

    public List<String> getSkills() {
        return new ArrayList<>(skills);
    }

    public void addSkill(String skill) {
        if (skill == null || skill.trim().isEmpty()) {
            throw new IllegalArgumentException("Skill cannot be empty");
        }
        skills.add(skill.trim());
    }

    public double getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(double experienceYears) {
        if (!Double.isFinite(experienceYears) || experienceYears < 0) {
            throw new IllegalArgumentException("Experience years cannot be negative");
        }
        this.experienceYears = experienceYears;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void displayCv() {
        System.out.println("Summary: " + summary);
        System.out.println("Education: " + education);
        System.out.println("Skills: " + skills);
        System.out.println("Experience years: " + experienceYears);
    }
}
