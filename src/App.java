import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class App extends javafx.application.Application {
    private final SystemManager manager = new SystemManager();
    private Company company; private CompanyHR hr; private User user;
    private final ListView<String> jobList = new ListView<>();
    private final Label status = new Label("Ready");
    private int jobCounter = 4; private int paymentCounter = 1;
    private java.util.List<AvailableJob> displayedJobs = new java.util.ArrayList<>();
    @Override public void start(Stage stage) {
        seed();
        TextField search = new TextField(); search.setPromptText("Search keyword");
        Button searchBtn = new Button("Search"); Button sortBtn = new Button("Sort by salary");
        Button applyBtn = new Button("Apply + Pay 100"); Button reviewBtn = new Button("HR Review + Accept");
        TextField title = new TextField(); title.setPromptText("New job title");
        TextField salary = new TextField(); salary.setPromptText("Salary");
        ComboBox<String> level = new ComboBox<>(); level.getItems().addAll("Junior","Senior","Expert"); level.setValue("Junior");
        Button postBtn = new Button("Post job");
        searchBtn.setOnAction(e -> { try { show(manager.searchJobs(search.getText())); } catch (Exception ex) { status.setText(ex.getMessage()); } });
        sortBtn.setOnAction(e -> { manager.sortJobs(JobSorter.bySalaryDescending()); show(manager.getJobs()); });
        postBtn.setOnAction(e -> { try { double s = Double.parseDouble(salary.getText()); String id = "J" + jobCounter++; AvailableJob job = switch (level.getValue()) { case "Senior" -> new Senior(id, title.getText(), s, 0); case "Expert" -> new Expert(id, title.getText(), s, 0, 25); default -> new Junior(id, title.getText(), s, 0); }; job.setCompany(company); manager.registerJob(job); company.postJob(job); show(manager.getJobs()); status.setText("Posted " + id); } catch (Exception ex) { status.setText(ex.getMessage()); } });
        applyBtn.setOnAction(e -> { try { int i = jobList.getSelectionModel().getSelectedIndex(); if (i < 0) { status.setText("Select a job first"); return; } var job = displayedJobs.get(i); var app = manager.submitApplication(user, job.getJobID()); manager.processPayment(app.getApplicationID(), new Fawry("P" + paymentCounter, SystemManager.APPLICATION_FEE, "FW-" + paymentCounter)); paymentCounter++; status.setText(app.getApplicationID() + " " + app.getStatus()); } catch (Exception ex) { status.setText(ex.getMessage()); } });
        reviewBtn.setOnAction(e -> { try { var app = manager.getApplications().stream().filter(a -> a.getStatus().equals("Submitted")).findFirst().orElseThrow(() -> new IllegalStateException("No submitted application")); hr.reviewApplication(app); hr.acceptApplication(app); status.setText(app.getApplicationID() + " " + app.getStatus()); } catch (Exception ex) { status.setText(ex.getMessage()); } });
        VBox root = new VBox(10, new Label("Online Job Portal"), new HBox(8, search, searchBtn, sortBtn), jobList, new HBox(8, title, salary, level, postBtn), new HBox(8, applyBtn, reviewBtn), status);
        root.setPadding(new Insets(14)); show(manager.getJobs());
        stage.setTitle("Online Job Portal"); stage.setScene(new Scene(root, 760, 520)); stage.show();
    }
    private void show(java.util.List<AvailableJob> jobs) { displayedJobs = new java.util.ArrayList<>(jobs); jobList.getItems().setAll(jobs.stream().map(j -> j.getJobID() + " - " + j.getPositionName() + " - " + j.getSalary() + " - bonus " + Math.round(j.calculateBonus())).toList()); }
    private void seed() {
        company = new Company("C1", "TechCorp", "Nasr City, Cairo"); manager.registerCompany(company);
        hr = new CompanyHR("Malak", 30, "hr12345"); company.addHR(hr);
        Remote remote = new Remote("Egypt", true, 8); company.addLocation(remote);
        Junior j = new Junior("J1", "Junior Java Developer", 15000, 0); j.setLocation(remote);
        Senior s = new Senior("J2", "Senior Java Developer", 40000, 0);
        Expert x = new Expert("J3", "Expert Java Architect", 70000, 0, 25);
        for (AvailableJob job : java.util.List.of(j, s, x)) { job.setCompany(company); manager.registerJob(job); company.postJob(job); }
        CV cv = new CV("Java developer", "Bachelor", 1, "CV.pdf"); cv.addSkill("Java");
        user = new User("Amr", 22, "pass123", cv, 20000); manager.registerUser(user);
    }
    public static void main(String[] args) { launch(args); }
}
