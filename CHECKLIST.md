# Online Job Portal — Checklist (Amr & Zeyad)

Deadline: Week 14, 20–26 Dec 2026. Only Amr and Zeyad are working on this.

## Sharing setup (do first, together)

- [ ] Create a private GitHub repo and push this folder (src/, README, AUDIT, CHECKLIST).
- [ ] Add .gitignore: bin/, *.class (never commit compiled files).
- [ ] Zeyad clones the repo; each person installs a JDK (17 or newer) and the
      VS Code Extension Pack for Java. The .vscode/settings.json on Amr's PC points
      to his NetBeans-bundled JDK by absolute path — it will NOT work on Zeyad's PC,
      so Zeyad adjusts or deletes that path locally.
- [ ] Rule: pull before starting, push after finishing a task, never edit the same
      file at the same time. One task = one commit with a clear message.

## Amr

- [ ] Differentiate calculateBonus(): Junior / Senior / Expert each compute differently.
- [ ] Differentiate calculateWorkingHours(): Remote vs Onsite behave differently.
- [ ] Connect CompanyLocation to AvailableJob (location field) so Remote/Onsite are used.
- [ ] Fix User.sendApplication() so it cannot bypass SystemManager and payment.
- [ ] Fix Company.postJob() so the job is registered and linked to its company.
- [ ] HR review: only Submitted applications, with accept/reject.
- [ ] Fixed application fee in SystemManager; wrong amount actually rejected.
- [ ] Prepare to explain: SystemManager, exception handling, generic sorting,
      why Person/Payment are abstract, why Payable/CompanyLocation are interfaces,
      payment extension (company pays instead).

## Zeyad

- [ ] Build the UI (graded): company posts jobs, user searches/applies/pays, HR reviews.
      Console menu is acceptable; Swing is better if time allows.
- [ ] Update the UML: add workingHours field to Remote/Onsite, show Application
      linked to User and AvailableJob, add SystemManager's extra methods,
      age as int, remove getPassword().
- [ ] Search improvements: by level, salary range, company (not only position name).
- [ ] Application status as enum with allowed transitions only.
- [ ] Gather the scattered Drive files / final submission package; test the full
      flow end to end on a clean clone.
- [ ] Prepare to explain: UI flow, UML design choices, inheritance/polymorphism
      in job levels and payment methods.

## Together (final day)

- [ ] Full demo rehearsal: post jobs, sort, search, apply, pay, HR accepts/rejects,
      plus one exception case.
- [ ] Agree on one sentence explaining the payment (application activation fee)
      and the extension answer (company could pay instead; Payment is independent).
- [ ] Final zip/repo link for submission; confirm deadline and presentation format.
