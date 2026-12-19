# Online Job Portal — Checklist (Amr & Zeyad)

Updated 19 Dec 2026 after Zeyad's investigation report.
Presentation week: 19–22 Dec 2026. Code + slides due on the LMS 24 hours before
the presentation. JavaFX GUI is worth 2 marks.
SystemManager and Main already exist and run (20 Java files) — the investigation
report was based on the older 18-class version, so its build order does not apply.

## Rules

- Pull before starting, push after finishing a task, one task = one commit.
- Never edit the same file at the same time.
- .vscode/settings.json contains Amr's absolute JDK path; adjust locally,
  do not commit your own absolute path.

## Done already

- [x] Person and User fixed by Zeyad (started before this split; pushing to the
      repo). Amr does not touch Person.java / User.java until that push lands,
      then verify: login checks password, no public getPassword(), age as int,
      CV handling. Anything missing there goes back on the list.

## Amr — flow and polymorphism fixes

- [ ] Differentiate calculateBonus(): Junior 5%, Senior 10%, Expert 15% of salary.
- [ ] Differentiate calculateWorkingHours(): Remote vs Onsite genuinely differ.
- [ ] Connect CompanyLocation to AvailableJob (location field); Remote gains
      country + insideCountry.
- [ ] Fix User.sendApplication() so it cannot bypass SystemManager and payment.
- [ ] Fix Company.postJob() so the job is registered and linked to its company.
- [ ] HR review: only Submitted applications, accept/reject.
- [ ] Fixed application fee in SystemManager; wrong amount actually rejected;
      same amount check in Visa and Fawry; no exposed PIN/code getters.
- [ ] Remove Payable interface (CompanyLocation already satisfies the interface
      requirement); Payment stays abstract, Visa/Fawry inherit from it.
- [ ] CV becomes its own class (summary, education, skills, experienceYears,
      filePath) instead of a String in User — only if Zeyad's User fix did not
      already cover it; coordinate before touching User.java.
- [ ] Experience as a composed part of AvailableJob (level, minYears,
      bonusRate, daysOff); Junior/Senior/Expert keep inheriting from AvailableJob.
- [ ] Prepare to explain: SystemManager, exception handling, generic sorting,
      abstract class vs interface, payment extension (company pays instead).

## Zeyad — GUI, UML, submission

- [ ] JavaFX GUI (2 marks): job list with search + sort, application form,
      payment choice (Visa/Fawry), HR review view. GUI calls SystemManager only.
- [ ] Update UML to match final code: workingHours field, Application linked to
      User + AvailableJob, CV class, Experience composition, Remote country,
      no Payable, age as int, no getPassword(), boolean not bool.
- [ ] Application status enum with allowed transitions only.
- [ ] Search improvements: by level, salary range, company.
- [ ] Slides + roles for the 15-minute presentation; submit code + slides on
      the LMS 24 hours before.
- [ ] End-to-end test on a clean clone; final submission package.
- [ ] Prepare to explain: GUI flow, UML choices, inheritance/polymorphism.

## Together, final

- [ ] Full demo rehearsal incl. one exception case and wrong-amount payment.
- [ ] Agree the one-sentence payment explanation + company-pays extension answer.
- [ ] Confirm exact presentation slot and LMS deadline.
