import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Tests for the most important rules of the project.
public class OnlineJobPortalTest {

    @Test
    void bonusDiffersPerLevel() {
        Junior junior = new Junior("J1", "Dev", 10000);
        Senior senior = new Senior("J2", "Dev", 10000);
        Expert expert = new Expert("J3", "Dev", 10000, 25);

        assertEquals(500, junior.calculateBonus(), 0.001);
        assertEquals(1000, senior.calculateBonus(), 0.001);
        assertEquals(1500, expert.calculateBonus(), 0.001);
    }

    @Test
    void wrongPaymentAmountRejected() {
        SystemManager manager = new SystemManager();
        manager.registerJob(new Junior("J1", "Dev", 10000));

        CV cv = new CV("s", "Bachelor", 1, "cv.pdf");
        User user = new User("Amr", 22, "pass123", cv, 20000);

        Application app = manager.submitApplication(user, "J1");
        Fawry wrongPayment = new Fawry("P1", 50, "FW-1");

        assertThrows(IllegalArgumentException.class,
                () -> manager.processPayment(app.getApplicationID(), wrongPayment));
        assertEquals("Pending", app.getStatus());
    }

    @Test
    void unpaidApplicationCannotSubmit() {
        CV cv = new CV("s", "Bachelor", 1, "cv.pdf");
        User user = new User("Amr", 22, "pass123", cv, 20000);
        Application app = new Application("APP-1", user, new Junior("J1", "Dev", 10000));

        assertThrows(IllegalStateException.class, () -> app.submit());
    }

    @Test
    void sortingBySalaryDescending() {
        List<AvailableJob> jobs = new ArrayList<AvailableJob>();
        jobs.add(new Junior("J1", "A", 10000));
        jobs.add(new Senior("J2", "B", 40000));

        JobSorter sorter = new JobSorter();
        sorter.sortJobs(jobs, JobSorter.bySalaryDescending());

        assertEquals("J2", jobs.get(0).getJobID());
    }

    @Test
    void hrCannotReviewPending() {
        CV cv = new CV("s", "Bachelor", 1, "cv.pdf");
        User user = new User("Amr", 22, "pass123", cv, 20000);
        Application app = new Application("APP-1", user, new Junior("J1", "Dev", 10000));

        CompanyHR hr = new CompanyHR("Malak", 30, "hr12345");
        assertThrows(IllegalStateException.class, () -> hr.reviewApplication(app));
    }
}
