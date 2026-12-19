public enum ApplicationStatus {
    PENDING("Pending"),
    SUBMITTED("Submitted"),
    REVIEWED("Reviewed"),
    ACCEPTED("Accepted"),
    REJECTED("Rejected");

    private final String label;

    ApplicationStatus(String label) { this.label = label; }

    public String getLabel() { return label; }

    public boolean canMoveTo(ApplicationStatus next) {
        switch (this) {
            case PENDING:
                return next == SUBMITTED;
            case SUBMITTED:
                return next == REVIEWED || next == ACCEPTED || next == REJECTED;
            case REVIEWED:
                return next == ACCEPTED || next == REJECTED;
            default:
                return false;
        }
    }

    public static ApplicationStatus fromLabel(String label) {
        if (label == null) throw new IllegalArgumentException("Status cannot be null");
        for (ApplicationStatus s : values()) {
            if (s.label.equalsIgnoreCase(label.trim()) || s.name().equalsIgnoreCase(label.trim())) return s;
        }
        throw new IllegalArgumentException("Unknown application status: " + label);
    }
}
