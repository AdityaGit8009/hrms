# Design and routes

Browser → Spring Security filters → MVC controller + validated DTO → transactional service → JPA repositories → Flyway-managed database.

Controllers do not accept employee identity for self-service mutations. The service resolves the logged-in account and its employee profile. Administrative mutations are guarded both by URL role rules and method authorization. Forms send CSRF tokens; logout is POST. No state-changing GET routes exist.

Employee rows are pessimistically locked for leave submission/cancellation/approval and attendance writes. This serializes per-employee allowance checks and duplicate attendance checks. Database constraints are the final protection for unique codes, accounts, job applications and attendance days. Version fields reject stale administrative forms; optimistic locking catches a concurrent update at flush/commit. Audit rows are inserted inside the same transaction as the business mutation.

Leave allowance includes both pending and approved requests in the same calendar year. A rejected or cancelled request frees allowance. Overlap checks include pending and approved requests, inclusive of start/end dates. Holidays are not excluded; only weekends are.

All displayed user text uses Thymeleaf escaped output. No third-party script or CDN is needed. A Content Security Policy restricts scripts/resources to the local origin. Password hashes are never rendered in templates. Account and employee IDs are internal identifiers, not authentication credentials.

| Route | Allowed users | Operations |
|---|---|---|
| `/login` | Public | GET page / POST login |
| `/` | Authenticated | GET aggregate overview |
| `/password` | Authenticated | GET form / POST own password change |
| `/logout` | Authenticated + CSRF | POST logout |
| `/user/profile` | Linked employee | GET own profile |
| `/user/leaves` | Linked employee | GET own records / POST request |
| `/user/leaves/cancel` | Request owner | POST pending cancellation |
| `/user/attendance` | Linked employee | GET own history |
| `/user/attendance/in`, `/out` | Linked employee | POST check-in/out |
| `/admin/employees` | HR, ADMIN | GET search/page / POST create |
| `/admin/departments` | HR, ADMIN | GET list / POST create |
| `/admin/leaves` | HR, ADMIN | GET page |
| `/admin/leaves/decision` | HR, ADMIN, not request owner | POST decision |
| `/admin/attendance` | HR, ADMIN | GET page |
| `/admin/jobs` | HR, ADMIN | GET page / POST create |
| `/admin/jobs/close` | HR, ADMIN | POST close |
| `/admin/applications` | HR, ADMIN | GET page / POST create |
| `/admin/applications/stage` | HR, ADMIN | POST valid transition |
| `/admin/accounts` | ADMIN | GET page / POST provision |
| `/admin/audit` | ADMIN | GET page |
| `/actuator/health` | Public | GET health status without details |

These are browser-oriented form endpoints, not a versioned REST API. Validation errors return 400, duplicate/stale persistence conflicts return 409, authorization failures return 403, and unauthenticated protected pages redirect to login. Missing entities handled by the not-found handler return 404. Business validation messages are rendered on a shared error page.

Single-node sessions are intentionally used. A production multi-node topology requires sticky sessions or a session store and testing. Password changes update the database; already-established sessions are not revoked globally. The MySQL profile trusts forwarded headers and should only be exposed behind a controlled proxy.
