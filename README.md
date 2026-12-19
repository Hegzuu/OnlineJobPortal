# Online Job Portal

Advanced Programming project (CSE331s), Faculty of Engineering, Ain Shams University.

Team: Zeyad Mohamed Abdelrahim, Amr Hegazy Elsaid, Malak Waleed Moustafa,
Nadine Nader Mohamed, Noura Muhammed Ezzat.

## About the project

A company posts job opportunities (Junior, Senior and Expert levels).
A user searches the jobs, applies, and pays a 100 application activation
fee by Visa or Fawry. Only after the payment is completed can the company
HR review the application and accept or reject it.

Application status: Pending -> Submitted -> Reviewed -> Accepted / Rejected.

## How to run

Console demo: run `src/Main.java`.

GUI: run `src/App.java`. It needs JavaFX, so the run configuration must
pass the JavaFX library path:

```
--module-path "path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml
```

Tests are in `test/OnlineJobPortalTest.java` (JUnit 5).

## Main ideas used

- Inheritance and abstract classes: Person, AvailableJob, Payment.
- Interfaces: Payable and CompanyLocation.
- Polymorphism: login, calculateBonus, processPayment, calculateWorkingHours.
- Composition: a User has a CV, a job has Experience and Requirements.
- Generic sorting of jobs by salary, bonus or name.
- Exception handling for invalid input and illegal status changes.
