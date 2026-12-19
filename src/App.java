import java.util.ArrayList;
import java.util.List;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// JavaFX window for the portal. Every button calls SystemManager,
// so the GUI cannot break any project rule.
public class App extends javafx.application.Application {

    private SystemManager manager = new SystemManager();
    private Company company;
    private CompanyHR hr;
    private User user;

    private ListView<String> jobList = new ListView<String>();
    private Label status = new Label("Ready");

    // The jobs that are shown on the screen right now (after search or sort)
    private List<AvailableJob> displayedJobs = new ArrayList<AvailableJob>();

    private int jobCounter = 4;
    private int paymentCounter = 1;

    @Override
    public void start(Stage stage) {
        seed();

        TextField search = new TextField();
        search.setPromptText("Search keyword");
        Button searchBtn = new Button("Search");
        Button sortBtn = new Button("Sort by salary");

        TextField title = new TextField();
        title.setPromptText("New job title");
        TextField salary = new TextField();
        salary.setPromptText("Salary");
        ComboBox<String> level = new ComboBox<String>();
        level.getItems().addAll("Junior", "Senior", "Expert");
        level.setValue("Junior");
        Button postBtn = new Button("Post job");

        ComboBox<String> payMethod = new ComboBox<String>();
        payMethod.getItems().addAll("Fawry", "Visa");
        payMethod.setValue("Fawry");
        Button applyBtn = new Button("Apply + Pay 100");
        Button reviewBtn = new Button("HR Review + Accept");
        Button rejectBtn = new Button("HR Reject");

        searchBtn.setOnAction(e -> {
            try {
                List<AvailableJob> results = manager.searchJobs(search.getText());
                show(results);
            } catch (Exception ex) {
                status.setText(ex.getMessage());
            }
        });

        sortBtn.setOnAction(e -> {
            manager.sortJobs(JobSorter.bySalaryDescending());
            show(manager.getJobs());
        });

        postBtn.setOnAction(e -> {
            try {
                double s = Double.parseDouble(salary.getText());
                String id = "J" + jobCounter;

                AvailableJob job;
                if (level.getValue().equals("Senior")) {
                    job = new Senior(id, title.getText(), s);
                } else if (level.getValue().equals("Expert")) {
                    job = new Expert(id, title.getText(), s, 25);
                } else {
                    job = new Junior(id, title.getText(), s);
                }

                job.setCompany(company);
                manager.registerJob(job);
                company.postJob(job);
                jobCounter++;
                show(manager.getJobs());
                status.setText("Posted " + id);
            } catch (Exception ex) {
                status.setText(ex.getMessage());
            }
        });

        applyBtn.setOnAction(e -> {
            try {
                int i = jobList.getSelectionModel().getSelectedIndex();
                if (i < 0) {
                    status.setText("Select a job first");
                    return;
                }
                AvailableJob job = displayedJobs.get(i);
                Application app = manager.submitApplication(user, job.getJobID());
                Payment payment;
                if (payMethod.getValue().equals("Visa")) {
                    payment = new Visa("P" + paymentCounter,
                            SystemManager.APPLICATION_FEE, "**** **** **** 1234");
                } else {
                    payment = new Fawry("P" + paymentCounter,
                            SystemManager.APPLICATION_FEE, "FW-" + paymentCounter);
                }
                manager.processPayment(app.getApplicationID(), payment);
                paymentCounter++;
                status.setText(app.getApplicationID() + " " + app.getStatus());
            } catch (Exception ex) {
                status.setText(ex.getMessage());
            }
        });

        reviewBtn.setOnAction(e -> {
            try {
                Application app = null;
                for (Application a : manager.getApplications()) {
                    if (a.getStatus().equals("Submitted")) {
                        app = a;
                        break;
                    }
                }
                if (app == null) {
                    throw new IllegalStateException("No submitted application");
                }
                hr.reviewApplication(app);
                hr.acceptApplication(app);
                status.setText(app.getApplicationID() + " " + app.getStatus());
            } catch (Exception ex) {
                status.setText(ex.getMessage());
            }
        });

        rejectBtn.setOnAction(e -> {
            try {
                Application app = null;
                for (Application a : manager.getApplications()) {
                    if (a.getStatus().equals("Submitted") || a.getStatus().equals("Reviewed")) {
                        app = a;
                        break;
                    }
                }
                if (app == null) {
                    throw new IllegalStateException("No application to reject");
                }
                if (app.getStatus().equals("Submitted")) {
                    hr.reviewApplication(app);
                }
                hr.rejectApplication(app);
                status.setText(app.getApplicationID() + " " + app.getStatus());
            } catch (Exception ex) {
                status.setText(ex.getMessage());
            }
        });

        HBox searchRow = new HBox(8, search, searchBtn, sortBtn);
        HBox postRow = new HBox(8, title, salary, level, postBtn);
        HBox actionRow = new HBox(8, payMethod, applyBtn, reviewBtn, rejectBtn);

        VBox root = new VBox(10, new Label("Online Job Portal"), searchRow,
                jobList, postRow, actionRow, status);
        root.setPadding(new Insets(14));

        show(manager.getJobs());
        stage.setTitle("Online Job Portal");
        stage.setScene(new Scene(root, 760, 520));
        stage.show();
    }

    // Shows the given jobs in the list and remembers them,
    // so Apply uses the job the user actually selected.
    private void show(List<AvailableJob> jobs) {
        displayedJobs = new ArrayList<AvailableJob>(jobs);
        jobList.getItems().clear();
        for (AvailableJob job : jobs) {
            String line = job.getJobID() + " - " + job.getPositionName()
                    + " - " + job.getSalary()
                    + " - bonus " + Math.round(job.calculateBonus());
            jobList.getItems().add(line);
        }
    }

    // Starting data: one company, one HR, three jobs and one user.
    private void seed() {
        company = new Company("C1", "TechCorp", "Nasr City, Cairo");
        manager.registerCompany(company);

        hr = new CompanyHR("Malak", 30, "hr12345");
        company.addHR(hr);

        Remote remote = new Remote("Egypt", true, 8);
        company.addLocation(remote);

        Junior j = new Junior("J1", "Junior Java Developer", 15000);
        j.setLocation(remote);
        Senior s = new Senior("J2", "Senior Java Developer", 40000);
        Expert x = new Expert("J3", "Expert Java Architect", 70000, 25);

        List<AvailableJob> seedJobs = new ArrayList<AvailableJob>();
        seedJobs.add(j);
        seedJobs.add(s);
        seedJobs.add(x);
        for (AvailableJob job : seedJobs) {
            job.setCompany(company);
            manager.registerJob(job);
            company.postJob(job);
        }

        CV cv = new CV("Java developer", "Bachelor", 1, "CV.pdf");
        cv.addSkill("Java");
        user = new User("Amr", 22, "pass123", cv, 20000);
        manager.registerUser(user);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
