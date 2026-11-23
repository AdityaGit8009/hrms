# Actual verification

- Maven `package`: succeeded with 15 tests, zero failures, zero errors.
- Java runtime: installed JDK 27; source/target language level: 17; Spring Boot 4.1.2.
- Flyway migration applied successfully to a fresh H2 database; Hibernate schema validation passed.
- All admin and employee Thymeleaf views rendered through Spring MVC integration tests.
- Packaged executable JAR started in a separate Java process, with a new in-memory H2 database and a randomly generated temporary bootstrap password.
- Live HTTP smoke run: 81 checks passed. This includes login, CSRF denial, role denial, department/employee/account creation, attendance, leave submission and approval, recruitment progression, committed audit events, populated pages and second-page navigation.
- Final validation-only DTO hardening was followed by the complete Maven test/package run. The live flow preceded that annotation-only hardening.

See `test-results.txt` and `live-smoke-results.json` for evidence. Temporary smoke data and passwords are not included in the deliverable.

Not exercised: live MySQL, HTTPS reverse proxy, clustered sessions, production load, concurrent stress, browser pixel/screenshot inspection and external identity providers. H2 compatibility mode does not substitute for a MySQL integration test. Read README scope before treating this as a production deployment.

Warnings observed: Flyway reports the installed H2 release is newer than its verified release, while migration and validation succeeded. JDK 27 emits forward-looking reflective-access/agent warnings in tests; they did not fail the build. Prefer the documented LTS JDK options for deployment and retest your selected runtime/database combination.
