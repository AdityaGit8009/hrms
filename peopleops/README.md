# PeopleOps — Advanced Spring Boot HRMS

An executable HR operations application following the supplied `hrms.zip` package layout. Built with Java 17 language compatibility, Spring Boot 4.1.2, Spring MVC, Thymeleaf, Spring Security, JPA and Flyway. The local build was exercised on the installed JDK 27.

## Start on Windows

From a repository checkout, open PowerShell in `peopleops/`. From the ZIP, open the extracted directory containing `pom.xml`. Install a supported JDK, preferably Java 21 or 25 LTS. Verify `java -version`; set `JAVA_HOME` to that JDK if the wrapper requests it.

```powershell
# First startup: choose your own 12–64 character administrator password.
$env:HRMS_ADMIN_PASSWORD = 'Replace-With-Your-Own-Strong-Password!'
.\mvnw.cmd spring-boot:run
```

Open http://localhost:8080 and sign in as `admin`, using the password you chose. The first build downloads Maven and dependencies. No separate database installation is needed for local mode. H2 persists data in `./data/`; restart from the same directory to reuse it.

The bootstrap password is used only when the account table is empty. Changing the environment variable later does not reset an existing password. Use **Change password** while logged in. No passwords are printed or shipped in the application configuration.

The ZIP also contains `dist/hrms-1.0.0.jar`, which can be launched without Maven:

```powershell
$env:HRMS_ADMIN_PASSWORD = 'Replace-With-Your-Own-Strong-Password!'
java -jar dist/hrms-1.0.0.jar
```

Stop with Ctrl+C. Set `$env:PORT='8081'` before startup if 8080 is occupied.

## Verify the server is ready

From a second PowerShell window, run `(Invoke-RestMethod 'http://localhost:8080/actuator/health').status`. A healthy instance returns `UP` and accepts sign-ins at `/login`. Substitute your configured port if you changed `PORT`.

## First-use walkthrough

1. As admin, create a department under **Departments**.
2. Create an employee under **Employees**. Employee codes and work emails must be unique.
3. Provision the employee's account under **Access management**. Use `EMPLOYEE`, `HR` or `ADMIN` as appropriate. Each employee has at most one account.
4. Sign out, then sign in as the employee to view their profile, check in/out and request leave.
5. Sign in as admin or a different HR employee and decide the pending leave. Self-approval is blocked.
6. Create a job, add a candidate, then move the candidate through Screening → Interview → Offer → Hired, or reject them.
7. Review the business events under **Audit trail** as admin.

The bootstrap administrator has no employee profile and cannot use employee self-service until a separate employee-linked account is provisioned. HR can manage workforce and recruitment records; only ADMIN can provision accounts and read the audit trail. Employees cannot access admin routes or other employees' leave/attendance through the self-service endpoints.

## Implemented modules

| Module | Working behavior |
|---|---|
| Authentication | Database-backed BCrypt passwords, server-side sessions, form login, logout, password change |
| Authorization | Route restrictions and service method authorization for ADMIN / HR / EMPLOYEE |
| Departments / employees | Creation, unique identifiers, employee search and pagination |
| Accounts | Admin-only provisioning; restricted roles; employee linking |
| Leave | Weekday calculation, annual allowance, pending reservations, overlap rejection, cancellation, approval/rejection with notes |
| Attendance | Server clock, one check-in and check-out per work date, personal and HR registers |
| Recruitment | Requisitions, closure, candidate deduplication per job and explicit stage transition rules |
| Audit | Business mutations recorded in the same transaction; read-only UI; actor and timestamps |
| Persistence | Versioned Flyway schema, foreign keys, uniqueness, optimistic versions and employee row locks |
| Operations | Health endpoint, environment configuration, MySQL profile, executable JAR, automated tests |

## Folder structure

```text
hrms/
  .mvn/wrapper/                Maven wrapper (from the supplied archive)
  mvnw / mvnw.cmd / pom.xml
  src/main/java/com/example/hrms/
    HrmsApplication.java
    controller/               MainController, AdminController, UserController
    dto/                      Validated form records
    model/                    JPA domain entities
    repo/                     Spring Data repositories
    service/                  Transactional business rules
    config/                   Security and first-admin bootstrap
    exception/                Consistent validation/conflict pages
  src/main/resources/
    templates/admin/          HR/admin pages
    templates/user/           Employee self-service
    templates/base.html       Shared responsive application layout
    static/css/               Local assets; no CDN dependency
    db/migration/             Versioned SQL schema
    application*.properties
  src/test/java/com/example/hrms/
  dist/                       Built executable JAR
  docs/                       Architecture, routes and validation report
```

The supplied ZIP was used as a structural reference. This is a fresh application in the same package and directory convention, with service/config/exception layers added. Existing database tables, data, old URL contracts and the large third-party material theme were not migrated. Do not point this application at the old database without a separately designed data migration. Original archive is untouched.

## Tests and rebuild

Run these commands from the directory containing `pom.xml`. The `package` goal runs the tests and writes the executable JAR under `target/`. Launch that JAR to try your source changes. Set `HRMS_ADMIN_PASSWORD` before the first launch against an empty database.

```powershell
.\mvnw.cmd test
.\mvnw.cmd package
java -jar target/hrms-1.0.0.jar
```

Tests use isolated in-memory H2 and the real Spring Security filter chain. They cover role denial, CSRF, real login, validation, templates, leave rules, self-approval, stale writes, attendance and recruitment transitions. See `docs/VALIDATION.md` for actual results and untested paths.

## MySQL profile

Create a new empty `hrms` database and a dedicated database user. Flyway creates the schema; do not manually import the old project tables.

```powershell
$env:SPRING_PROFILES_ACTIVE = 'mysql'
$env:DB_URL = 'jdbc:mysql://localhost:3306/hrms'
$env:DB_USER = 'hrms_app'
$env:DB_PASSWORD = 'your-database-password'
$env:HRMS_ADMIN_PASSWORD = 'your-initial-administrator-password'
.\mvnw.cmd spring-boot:run
```

This profile enables secure session cookies and assumes HTTPS via a trusted reverse proxy. For a local HTTP-only MySQL evaluation, explicitly set `$env:SERVER_SERVLET_SESSION_COOKIE_SECURE='false'`; keep secure cookies for HTTPS deployment. MySQL integration was not exercised unless explicitly noted in the validation report.

To return to the file-backed H2 database in the same PowerShell window, stop the application, run `$env:SPRING_PROFILES_ACTIVE = 'local'`, and restart it from the original working directory. The selected profile determines which database supplies your account and employee records.

## Scope and operating assumptions

This is an advanced runnable enterprise-pattern foundation, not a certified production HR/payroll product. It implements one organization, 24 weekdays of leave per calendar year, no public holiday calendar, one attendance interval per Asia/Kolkata date, and no overnight shifts. Pending leave reserves allowance; approved leave cannot be cancelled by employees. Leave spans stay inside one year and at most 61 calendar days. Rejected/cancelled leave releases reservations.

Employee editing/offboarding, password recovery, MFA/SSO, account disable UI, payroll/tax compliance, salary processing, document uploads, email notifications, multi-tenancy and distributed sessions are outside this delivery. The audit log is application append-only, not cryptographically tamper-proof or immutable against database administrators. Sign-in failures are not a business audit event. Department selectors and self-service history load complete lists; very large installations need bounded selectors/history queries. Recruitment status changes do not automatically create an employee record.

Before organization-wide deployment: adapt leave/attendance policy, add your identity provider and account lifecycle, perform a real MySQL/load/security assessment, and establish TLS, backups/restore drills and operational monitoring. These are deployment work, not claims established by the included local tests.

## Framework references

- Spring Boot requirements: https://docs.spring.io/spring-boot/system-requirements.html
- Spring Security CSRF: https://docs.spring.io/spring-security/reference/servlet/exploits/csrf.html
- Spring Security form login: https://docs.spring.io/spring-security/reference/servlet/authentication/passwords/form.html

The implementation uses Spring Security's form login and Thymeleaf integration to include CSRF tokens on mutation forms.
