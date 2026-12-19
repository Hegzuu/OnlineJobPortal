import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class OnlineJobPortalTest {
    @Test void bonusDiffersPerLevel() {
        assertEquals(500, new Junior("J1","Dev",10000,0).calculateBonus(), 0.001);
        assertEquals(1000, new Senior("J2","Dev",10000,0).calculateBonus(), 0.001);
        assertEquals(1500, new Expert("J3","Dev",10000,0,25).calculateBonus(), 0.001);
    }
    @Test void wrongPaymentAmountRejected() {
        SystemManager m = new SystemManager();
        m.registerJob(new Junior("J1","Dev",10000,0));
        User u = new User("Amr",22,"pass123",new CV("s","Bachelor",1,"cv.pdf"),20000);
        Application app = m.submitApplication(u,"J1");
        assertThrows(IllegalArgumentException.class, () -> m.processPayment(app.getApplicationID(), new Fawry("P1",50,"FW-1")));
        assertEquals("Pending", app.getStatus());
    }
    @Test void unpaidApplicationCannotSubmit() {
        User u = new User("Amr",22,"pass123",new CV("s","Bachelor",1,"cv.pdf"),20000);
        Application app = new Application("APP-1", u, new Junior("J1","Dev",10000,0));
        assertThrows(IllegalStateException.class, app::submit);
    }
    @Test void sortingBySalaryDescending() {
        List<AvailableJob> jobs = new ArrayList<>(List.of(new Junior("J1","A",10000,0), new Senior("J2","B",40000,0)));
        new JobSorter().sortJobs(jobs, JobSorter.bySalaryDescending());
        assertEquals("J2", jobs.get(0).getJobID());
    }
    @Test void hrCannotReviewPending() {
        User u = new User("Amr",22,"pass123",new CV("s","Bachelor",1,"cv.pdf"),20000);
        Application app = new Application("APP-1", u, new Junior("J1","Dev",10000,0));
        assertThrows(IllegalStateException.class, () -> new CompanyHR("Malak",30,"hr12345").reviewApplication(app));
    }
}
