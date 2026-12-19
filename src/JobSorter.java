
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class JobSorter {

    public <T extends AvailableJob> void sortJobs(
            List<T> jobs,
            Comparator<? super T> comparator) {

        if (jobs == null || comparator == null) {
            throw new IllegalArgumentException(
                "Jobs list and comparator cannot be null"
            );
        }

        Collections.sort(jobs, comparator);
    }
}
