import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class JobSorter {
    public <T extends AvailableJob> void sortJobs(List<T> jobs, Comparator<? super T> comparator) {
        if (jobs == null || comparator == null) {
            throw new IllegalArgumentException("Jobs list and comparator cannot be null");
        }
        Collections.sort(jobs, comparator);
    }

    public static Comparator<AvailableJob> bySalaryDescending() {
        return Comparator.comparingDouble(AvailableJob::getSalary).reversed();
    }

    public static Comparator<AvailableJob> byBonusDescending() {
        return Comparator.comparingDouble(AvailableJob::calculateBonus).reversed();
    }

    public static Comparator<AvailableJob> byPositionName() {
        return Comparator.comparing(AvailableJob::getPositionName, String.CASE_INSENSITIVE_ORDER);
    }
}
