# Student Course Management System

This is a Spring Boot web application built using Spring MVC, Spring Data JPA, JSP, JSTL, and H2 database. It manages `Student` and `Course` entities with a many-to-many relationship using a join table. The project supports `Create`, `Read`, and `Update` operations and is written in a beginner-friendly way.

The project uses `Spring Boot 4.0.6`, which was the latest stable Spring Boot release verified from Spring's official release pages on **May 3, 2026**.

## Tech Stack

- Java 17
- Spring Boot 4.0.6
- Spring MVC
- Spring Data JPA / Hibernate
- JSP + JSTL
- H2 Database
- Maven + Maven Wrapper
- JUnit 5 + Mockito

## Main Features

- Add new students with validation
- Add new courses with validation
- Edit student details and enrolled courses
- Edit course details and assigned students
- Show all students and courses in JSP tables
- Show student-course relationship in the UI
- Use a custom `INNER JOIN` JPQL query for enrolled students
- Handle duplicate data and generic exceptions using `@ControllerAdvice`
- Load 10 sample students and 10 sample courses automatically at startup

## Entity Relationship Design

- One `Student` can enroll in many `Course` records.
- One `Course` can contain many `Student` records.
- This relationship is implemented using a join table named `student_course`.

## Project Structure

```text
student-course-management/
├── .mvn/
├── docs/
├── mvnw
├── mvnw.cmd
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/example/studentcoursemanagement/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── exception/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   └── service/
│   │   ├── resources/
│   │   │   ├── static/css/
│   │   │   ├── application.properties
│   │   │   └── data.sql
│   │   └── webapp/WEB-INF/jsp/
│   │       ├── add-course.jsp
│   │       ├── add-student.jsp
│   │       ├── edit.jsp
│   │       ├── error.jsp
│   │       ├── index.jsp
│   │       └── list.jsp
│   └── test/java/com/example/studentcoursemanagement/
│       ├── repository/
│       └── service/
└── .gitignore
```

## How to Run

### 1. Prerequisites

- Install `JDK 17` or higher
- Internet connection is needed only the first time so Maven Wrapper can download Maven and dependencies

### 2. Open the project folder

```bash
cd student-course-management
```

### 3. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux/macOS:

```bash
./mvnw spring-boot:run
```

### 4. Open in browser

- Main App: `http://localhost:8080/`
- List Page: `http://localhost:8080/list`
- H2 Console: `http://localhost:8080/h2-console`

H2 Console values:

- JDBC URL: `jdbc:h2:mem:studentcoursedb`
- User Name: `sa`
- Password: leave blank

## Sample Data

- 10 students are inserted automatically
- 10 courses are inserted automatically
- Multiple records are added in the `student_course` join table to show many-to-many enrollment

## Testing

Run tests with:

```powershell
.\mvnw.cmd test
```

The test suite covers:

- Repository custom query methods
- Service create and update methods using Mockito

## JSP Pages Included

- `index.jsp`
- `add-student.jsp`
- `add-course.jsp`
- `list.jsp`
- `edit.jsp`
- `error.jsp` (extra page for exception handling)

## Screenshot Description

### 1. Home Page

The home page shows a clean dashboard with summary cards for total students, total courses, and students with enrollments. It also has quick action buttons to add a student, add a course, open the list page, and open the H2 console.

### 2. Add Student Page

This page shows a form with inputs for name, email, age, and department. Below that, multiple courses appear as checkbox cards so the student can be enrolled at the same time.

### 3. Add Course Page

This page contains course title, course code, credits, and instructor name fields. It also displays a student selection area using checkbox cards.

### 4. List Page

The list page displays two tables. One table shows students along with enrolled courses. The second table shows courses and the students assigned to them. Edit buttons are visible on both tables.

### 5. Edit Page

The edit page loads existing student or course data into the form. The already selected courses or students remain checked, making the update process easy.

### 6. Error Page

If duplicate email or duplicate course code is submitted, an error page is shown with a user-friendly message and navigation buttons.

## Important Notes

- The project uses `war` packaging because JSP works best with Spring Boot executable war support.
- `data.sql` is used for initial sample records.
- `spring.jpa.hibernate.ddl-auto=create` recreates tables on startup.

## Documentation Files

- PDF content draft: [docs/pdf-content.md](docs/pdf-content.md)
- Screenshot notes: [docs/sample-screenshots.md](docs/sample-screenshots.md)

## Submission Ready

This project is structured so it can be:

- copied directly into an IDE like IntelliJ IDEA or Eclipse
- run with Maven Wrapper
- used for viva/demo
- submitted to GitHub
- converted into PDF report using the provided documentation file
