# HRMS – Human Resource Management System

A web-based **Human Resource Management System (HRMS)** built using **Java and Spring Boot**.

The goal of this project is to create a practical and maintainable HR management application that can be used as a learning resource and gradually extended into a complete employee management solution.

The project is open source and welcomes improvements, bug fixes, feature suggestions, and contributions from other developers.

## PeopleOps HRMS

PeopleOps is a second Spring Boot application in this repository. Employees can check in and out, request leave and track approvals. HR staff can manage departments, employee records and recruitment. Administrators can provision accounts and review the audit trail.

To start PeopleOps from the repository root in PowerShell 7.1 or later, choose a 12–64 character password for the first administrator account. The default local profile stores data in H2.

```powershell
cd peopleops
$env:HRMS_ADMIN_PASSWORD = Read-Host 'Choose your initial admin password' -MaskInput
.\mvnw.cmd spring-boot:run
```

Open http://localhost:8080 and sign in as `admin`. The project guide includes the first-use walkthrough, test commands and MySQL configuration. [PeopleOps project guide](peopleops/README.md) · [Hindi quick start](peopleops/START_HERE_HINDI.md)

## About the Project

Managing employee-related information manually can become difficult as an organization grows.

This HRMS project is being developed to provide a structured web application where common HR-related workflows can be managed from one place.

It is also intended to help developers understand how a real-world Java web application can be structured using Spring Boot, MVC architecture, database persistence, server-side templates, and deployment tools.

The project is currently under active development, and more HR modules will be added over time.

## Public careers browser demo

[Open the live demo](https://adityagit-hrms-careers.vercel.app)

Run `python tools/build-public-preview.py target/public-preview` from the repository root, then open `target/public-preview/index.html`. The standalone guide reuses the public careers page's recruitment stages, artwork, and interactive FAQ.

The complete root HRMS application runs on Spring Boot with MySQL. The PeopleOps application has its own startup and persistence settings.

## Implemented workflows

| Area | Current entry points |
| --- | --- |
| Public site | [MainController](src/main/java/com/example/hrms/controller/MainController.java) serves registration, sign-in, job listings and contact enquiries. |
| Job seeker | [UserController](src/main/java/com/example/hrms/controller/UserController.java) handles the candidate dashboard, profile, job applications, responses and password changes. |
| Administrator | [AdminController](src/main/java/com/example/hrms/controller/AdminController.java) manages job postings, applications, enquiries, feedback and complaints. |

The application renders [Thymeleaf templates](src/main/resources/templates). The planned modules below describe possible extensions.

## Tech Stack

* Java 17
* Spring Boot
* Spring MVC
* Spring Data JPA
* Thymeleaf
* MySQL
* Maven
* HTML
* CSS
* JavaScript
* Bootstrap
* Docker

## Project Goals

The main goals of this project are:

* Build a practical HR management application
* Organize employee and HR-related information efficiently
* Follow a clean Spring Boot application structure
* Provide a useful reference project for Java developers
* Make the project easy to understand, modify, and extend
* Encourage open-source learning and collaboration

## Planned Modules

The following roadmap applies to the application at the repository root.

* Employee Management
* Department Management
* Attendance Management
* Leave Management
* Employee Profiles
* HR Dashboard
* Payroll-related functionality
* Role and User Management
* Reports and HR Records

Some modules may still be under development.

## Project Structure

```text
hrms/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   │
│   └── test/
│
├── peopleops/    Independent HR operations application
├── material/
├── .mvn/
├── Dockerfile
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Requirements

Before running the project, make sure you have:

* Java 17 or later
* MySQL
* Maven, or use the included Maven Wrapper
* Git

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/AdityaGit8009/hrms.git
```

### 2. Open the project

```bash
cd hrms
```

### 3. Configure the database

Create a local MySQL database for the application. Set `DB_URL` to its JDBC URL, `DB_USERNAME` to its login and `DB_PASSWORD` to that login's password in the shell from which you start the server. The application listens on port 8282 by default. Set `PORT` to use a different listening port. The [runtime configuration](src/main/resources/application.properties) reads these environment variables.

### 4. Run the Application

In PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux/macOS:

```bash
./mvnw spring-boot:run
```

If Maven is already installed:

```bash
mvn spring-boot:run
```

## Local verification

From the repository root, run `.\mvnw.cmd test` on Windows or `./mvnw test` on macOS and Linux. Tests use a separate H2 database in MySQL compatibility mode. The normal application continues to use the MySQL connection configured above.

## Docker Support

A `Dockerfile` is included in the repository, making it possible to containerize the application for deployment.

Build the Docker image:

```bash
docker build -t hrms .
```

Run it:

```bash
docker run --env DB_URL --env DB_USERNAME --env DB_PASSWORD --env PORT=10000 -p 8080:10000 hrms
```

Set `DB_URL`, `DB_USERNAME` and `DB_PASSWORD` in the shell before running the container. Open `http://localhost:8080`; the command maps that host port to port 10000 in the container. Use a database hostname reachable from inside the container. If MySQL runs on the host with Docker Desktop, use `host.docker.internal` in the JDBC URL.

## Open Source

This project is publicly available so developers can explore the code, learn from it, suggest improvements, report problems, and contribute new functionality.

The project is still growing, so contributions that improve code quality, documentation, usability, testing, or HR-related functionality are welcome.

## Contributing

Contributions are welcome.

A simple contribution workflow:

1. Fork the repository
2. Create a new branch
3. Make your changes
4. Commit your changes
5. Push the branch to your fork
6. Open a Pull Request

You can also create an issue for bugs, feature requests, or suggestions.

## Development Status

🚧 **Under Active Development**

The application is being improved continuously. Existing code may change as new modules, better architecture, validation, security, testing, and deployment improvements are introduced.

## Why This Project Exists

The purpose of this repository is not only to build an HRMS application but also to provide a practical open-source Java project that developers can study and extend.

Real-world projects are one of the best ways to understand concepts such as:

* MVC architecture
* Database relationships
* CRUD operations
* Server-side rendering
* Application configuration
* Deployment
* Containerization
* Maintaining a growing codebase

## Feedback

Suggestions and improvements are welcome.

If you find an issue or have an idea that can improve the project, feel free to open a GitHub Issue or submit a Pull Request.

## Repository

GitHub:

https://github.com/AdityaGit8009/hrms

## Maintainer

Maintained by **AdityaGit8009**

GitHub:

https://github.com/AdityaGit8009

---

If you find this project useful, consider giving it a ⭐ on GitHub.

Your support and contributions can help the project grow into a more complete open-source HRMS solution.
