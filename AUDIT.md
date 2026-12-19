# Online Job Portal — Flow Audit (2026-12-19)

Full read-through of all 20 Java files against the project PDF and UML.

## Must fix (flow breaks / fake polymorphism)

1. `calculateBonus()` is identical in Junior/Senior/Expert (`return getBonus();`),
   although the UML note says the implementations differ.
2. `calculateWorkingHours()` is identical in Remote/Onsite (returns the stored field).
3. `CompanyLocation` is orphaned: `AvailableJob` has no location field, so
   Remote/Onsite are never used anywhere in the program.
4. `User.sendApplication(job)` bypasses SystemManager and payment: it creates an
   orphan Application and submits it directly, breaking the UML rule that an
   application is received only after payment.
5. `Company.postJob(job)` only prints; the job is never registered, so it cannot
   be searched or applied to. There is also no link between a job and its company,
   nor between CompanyHR and a company.
6. `CompanyHR.reviewApplication()` reviews any application, even a Pending unpaid
   one, and always sets "Reviewed" — no accept/reject, no state check.
7. Payment amount is meaningless: SystemManager calls
   `payment.processPayment(payment.getAmount())`, so the amount always matches and
   the wrong-amount path can never happen. No fixed application fee is defined;
   the payer chooses any amount. Visa PIN / Fawry code are never verified, and
   `getPin()`/`getCode()` expose them.
8. `User.searchJob()` only prints a message; real search lives in SystemManager
   and matches position name only.

## Should fix (design weaknesses a doctor may probe)

9. Application status is a free-form String with a public setter — any status,
   any transition, bypassing all rules. An enum would fix this.
10. Mutable IDs: `setJobID`, `setApplicationID`, `setCompanyID` can be called after
    registration, breaking duplicate checks and SystemManager's internal maps.
11. Duplicate-application check uses object identity (`==`); the same person as a
    new User object can apply twice. Person has no unique username/email.
12. Payment reuse check uses identity too; same paymentID in a new object passes.
    Public `setAmount`/`setStatus` allow tampering after completion.
13. `login()` only prints; no credential check. Password stored in plaintext with
    a public `getPassword()`.
14. Person.age is double with no upper bound; Requirements.minExperience is double.
15. User.expectedSalary and Requirements are never used for matching; User has no
    experience field to compare against minExperience.
16. Expert.daysOff is display-only. The `bonus` field plus `calculateBonus()`
    is ambiguous (stored value vs computed value).
17. Sorting mutates the manager's job list order permanently.
18. registerJob requires no company/HR authorization; anyone can register a job.
19. A Requirements object can be shared across jobs and mutated (weak composition).
20. No UI yet (graded) and no persistence; Main is only a demo.

## Already sound

- Setter validation / exception handling across classes.
- Generic JobSorter with caller-supplied Comparator.
- SystemManager duplicate ID checks, unknown-job exception, payment-before-submit rule.
- displayDetails() calling calculateBonus() polymorphically.
