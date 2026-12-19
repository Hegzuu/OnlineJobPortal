# Online Job Portal — Checklist (Amr & Zeyad)

Updated 19 Dec 2026 evening. Presentation week 19–22 Dec 2026; code + slides
due on the LMS 24 hours before the presentation. JavaFX GUI is worth 2 marks.

## Done (Zeyad, all pushed)

- [x] Person: age int 0–120, checkPassword, no getPassword, password >= 6 chars.
- [x] User + CV class; searchJobs returns results; sendApplication returns app.
- [x] CompanyHR: int age, company link, review only Submitted, accept/reject.
- [x] Company: stores HRs/jobs/locations; postJob saves, rejects duplicate ID.
- [x] AvailableJob + Experience composition; company/location links;
      bonus Junior 5% / Senior 10% / Expert 15% of salary.
- [x] Requirements.isMetBy(CV); Remote country/insideCountry, no commute;
      Onsite commuteHours added to working hours.
- [x] Application linked to User/Job/Payment, paymentRequired gate;
      ApplicationStatus enum with allowed transitions only.
- [x] Payment: no public setStatus, amount locked after completion,
      wrong amount FAILED; Visa maskedCardNumber; Fawry referenceCode.
- [x] JobSorter comparators; SystemManager users + registerUser,
      APPLICATION_FEE = 100 enforced, search by keyword/level/salary/company.
- [x] Main runs the full flow end to end.

## Amr — remaining

- [ ] Pull latest, compile and run Main on his PC; report any breakage.
- [ ] Final UML diagram matching the code (grouped, readable version ready;
      verify against final code before submission).
- [ ] JUnit tests (bonus): bonus differs per level, wrong payment amount
      rejected, unpaid application cannot submit, sorting by salary.
- [ ] Presentation slides + his speaking part; rehearse explanations:
      SystemManager, exception handling, generic sorting, abstract vs
      interface, payment extension (company pays instead).
- [ ] Submit code + slides PDF on the LMS 24 hours before the presentation.

## Zeyad — remaining

- [ ] JavaFX GUI (2 marks) calling SystemManager only: company posts jobs,
      user searches/applies/pays, HR reviews/accepts/rejects.
- [ ] His speaking part for the presentation; rehearse GUI flow and
      inheritance/polymorphism explanations.
- [ ] End-to-end test on a clean clone with the GUI.

## Together, final

- [ ] Full demo rehearsal incl. one exception case and wrong-amount payment.
- [ ] Agree the one-sentence payment explanation + company-pays extension.
- [ ] Confirm exact presentation slot and LMS deadline.
