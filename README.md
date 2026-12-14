# JobTracker

A job application tracker, built step by step as a Java learning project.
Each phase applies a new set of concepts, from plain Java to a full-stack application.

## Roadmap

| Phase | Scope | Status |
|---|---|---|
| 0 | Domain model in plain Java (console) | Done |
| 1 | Full console app: menu, in-memory repository behind an interface, custom exceptions, Generics, Lambdas, Streams and Optional for filters and statistics | Next |
| 2 | Spring Boot REST API + PostgreSQL | Planned |
| 3 | Automated tests + Docker | Planned |
| 4 | Angular front end | Planned |

## Domain model

| Class | Responsibility |
|---|---|
| `Company` | Immutable: name and country are required, city is optional. |
| `JobApplication` | Auto-generated id, company, position, submission date, current status and its interviews. |
| `Interview` | Date and type are required; notes can be added afterwards. |
| `ApplicationStatus` | `SENT`, `INTERVIEWING`, `OFFER`, `REJECTED`, `WITHDRAWN`. |
| `InterviewType` | `HR`, `TECHNICAL`, `CULTURAL`, `FINAL`. |

## Design decisions

- The status only changes through methods like `scheduleInterview()` or `recordOffer()`, never through a setter. `OFFER`, `REJECTED` and `WITHDRAWN` are final: any further change throws `IllegalStateException`.
- The `Interview` constructor is package-private, so interviews can only be created through `JobApplication.scheduleInterview(...)`.
- `getInterviews()` returns an unmodifiable copy, so the internal list can't be changed from outside.

## How to run

Requires JDK 21.

```bash
javac -d out $(find src -name "*.java")
java -cp out com.lukas.jobtracker.Main
```
